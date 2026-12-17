package util;

import java.util.Properties;
import jakarta.mail.*;
import jakarta.mail.internet.*;

public class MailUtilLocal {

    public static void sendMail(
            String to,
            String from,
            String subject,
            String body,
            boolean bodyIsHTML)
            throws MessagingException {

        Properties props = new Properties();

        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.host", "localhost");
        props.put("mail.smtp.port", "25");

        Session session = Session.getInstance(props);

        MimeMessage message = new MimeMessage(session);

        message.setSubject(subject, "UTF-8");

        if (bodyIsHTML) {
            message.setContent(
                    body, "text/html; charset=UTF-8");
        } else {
            message.setText(body, "UTF-8");
        }

        message.setFrom(new InternetAddress(from));

        message.setRecipient(
                Message.RecipientType.TO,
                new InternetAddress(to)
        );

        Transport.send(message);
    }
}
