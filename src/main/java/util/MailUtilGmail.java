package util;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

public class MailUtilGmail {

    public static void sendMail(
            String to,
            String subject,
            String body,
            boolean bodyIsHTML)
            throws MessagingException {

        String username = System.getenv("MAIL_USER");
        String password = System.getenv("MAIL_PASSWORD");

        if (username == null || username.isBlank()
                || password == null || password.isBlank()) {
            throw new MessagingException(
                    "Missing mail configuration.");
        }

        Properties props = new Properties();

        props.put("mail.transport.protocol", "smtps");
        props.put("mail.smtps.host", "smtp.gmail.com");
        props.put("mail.smtps.port", "465");
        props.put("mail.smtps.auth", "true");
        props.put("mail.smtps.ssl.enable", "true");
        props.put("mail.smtps.ssl.checkserveridentity", "true");
        props.put("mail.smtps.connectiontimeout", "10000");
        props.put("mail.smtps.timeout", "10000");
        props.put("mail.smtps.writetimeout", "10000");

        Session session = Session.getInstance(props);

        MimeMessage message = new MimeMessage(session);

        message.setSubject(subject, "UTF-8");

        if (bodyIsHTML) {
            message.setContent(
                    body, "text/html; charset=UTF-8");
        } else {
            message.setText(body, "UTF-8");
        }

        message.setFrom(new InternetAddress(username));

        message.setRecipient(
                Message.RecipientType.TO,
                new InternetAddress(to, true)
        );

        try (Transport transport =
                     session.getTransport("smtps")) {

            transport.connect(username, password);

            transport.sendMessage(
                    message,
                    message.getAllRecipients()
            );
        }
    }
}
