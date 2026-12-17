package org.example;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.mail.MessagingException;
import data.UserDB;
import util.MailUtilGmail;

public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String url = "/index.jsp";
        String message = "";

        String action = req.getParameter("action");

        if (action == null) {
            action = "join";
        }

        if ("add".equals(action)) {

            String firstName = req.getParameter("firstName");
            String lastName = req.getParameter("lastName");
            String email = req.getParameter("email");

            User user = new User(firstName, lastName, email);

            try {
                if (email == null || email.isBlank()
                        || firstName == null || firstName.isBlank()
                        || lastName == null || lastName.isBlank()) {

                    message = "Please fill out all fields.";

                } else if (UserDB.emailExists(email)) {

                    message = "This email address already exists. "
                            + "Please enter another email address.";

                } else if (UserDB.insert(user) == 1) {

                    String subject = "Welcome to our email list";

                    String body = "Hello " + firstName + ",\n\n"
                            + "Your registration was successful.\n"
                            + "Welcome to our mailing list!\n\n"
                            + "Best regards,\n"
                            + "JPA Database Team";

                    try {
                        MailUtilGmail.sendMail(
                                email, subject, body, false);

                        req.setAttribute("mailMessage",
                                "A welcome email has been sent.");

                    } catch (MessagingException e) {

                        log("Unable to send welcome email.", e);

                        req.setAttribute("mailMessage",
                                "Registration successful, but the "
                                        + "welcome email could not be sent.");
                    }

                    url = "/thanks.jsp";

                } else {

                    message = "Unable to save user.";
                }

            } catch (IllegalStateException e) {

                log("Database connection error.", e);
                message = "Database connection error.";
            }

            req.setAttribute("user", user);
            req.setAttribute("message", message);
        }

        getServletContext()
                .getRequestDispatcher(url)
                .forward(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        doPost(req, resp);
    }
}
