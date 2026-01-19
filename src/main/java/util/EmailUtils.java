package util;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;

import java.io.File;
import java.util.Properties;

public class EmailUtils {
    public static void sendTestReport(String reportPath) {
        final String senderEmail = "tomhhuangshu@gmail.com";
        final String appPassword = "hpdegdmzukkurjrm";
        final String recipientEmail = "tomhhuangshu@gmail.com";
        // Smtp server properties
        Properties properties = new Properties();
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.port", "587");
        // create session with auth
        Session session = Session.getInstance(properties, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication(){
                return new PasswordAuthentication(senderEmail, appPassword);
            }
        });
        session.setDebug(true);
        try {
            // creat email message
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(senderEmail));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipientEmail) );
            message.setSubject("Test Email from Java with attach.");
            message.setText("Hello, this is a test email from Java using Gmail.");

            // attach test result
            MimeBodyPart textPart = new MimeBodyPart();
            textPart.setText("Hello, this is a test email from Java using Gmail.");

            MimeBodyPart attachmentPart = new MimeBodyPart();
            String filePath = System.getProperty("user.dir") + "/report/ExtentReport.html";
            System.out.println("Attachment file path: " + reportPath);
            attachmentPart.attachFile(new File(filePath));

            // combine body and attachment part
            MimeMultipart multipart = new MimeMultipart();
            multipart.addBodyPart(textPart);
            multipart.addBodyPart(attachmentPart);
            message.setContent(multipart);


            //send
            Transport.send(message);
            System.out.println("Email sent.");
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();

        }

    }
}
