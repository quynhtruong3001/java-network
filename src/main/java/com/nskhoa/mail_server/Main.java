package com.nskhoa.mail_server;

import java.util.Properties;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class Main {
    public static void main(String[] args) throws MessagingException {
        String to = "veyade43413@gmail.com";
        String from = "academytestjava@gmail.com";
        String host = "smtp.gmail.com";



        Properties properties = System.getProperties();

        properties.put("mail.smtp.host", host);
        properties.put("mail.smtp.port", "465");
        properties.put("mail.smtp.ssl.enable", "true");
        properties.put("mail.smtp.auth", "true");

        Session session = Session.getInstance(properties, new AuthenticatorImpl("academytestjava@gmail.com", "academytestjava123"));

        session.setDebug(true);

        MimeMessage message = new MimeMessage(session);

        message.setFrom(new InternetAddress(from));

        message.addRecipient(Message.RecipientType.TO, new InternetAddress(to));

        message.setSubject("This is the Subject Line!");

        message.setText("This is actual message");

        System.out.println("Sending Email ...");
        Transport.send(message);

    }
}
