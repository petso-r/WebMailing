package controllers;

import jakarta.mail.*;
import jakarta.mail.internet.MimeUtility;
import models.EmailMessage;
import models.Attachment;
import org.jsoup.Jsoup;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class EmailReader {

    public static List<EmailMessage> readEmails(String email, String password, String filterFrom) throws Exception {
        List<EmailMessage> result = new ArrayList<>();

        Properties props = new Properties();
        props.put("mail.store.protocol", "pop3");
        props.put("mail.pop3.host", "pop.gmail.com");
        props.put("mail.pop3.port", "995");
        props.put("mail.pop3.ssl.enable", "true");

        Session session = Session.getInstance(props);
        Store store = session.getStore("pop3s");
        store.connect("pop.gmail.com", email, password);

        Folder inbox = store.getFolder("INBOX");
        inbox.open(Folder.READ_ONLY);

        Message[] messages = inbox.getMessages();

        for (Message message : messages) {
            String from = MimeUtility.decodeText(message.getFrom()[0].toString());

            if (filterFrom != null && !filterFrom.isEmpty()) {
                if (!from.toLowerCase().contains(filterFrom.toLowerCase())) {
                    continue;
                }
            }

            String subject = MimeUtility.decodeText(message.getSubject());

            List<Attachment> attachments = new ArrayList<>();
            String content = getTextAndAttachmentsFromMessage(message, attachments);

            EmailMessage emailMessage = new EmailMessage(from, subject, content, attachments);
            result.add(emailMessage);
        }

        inbox.close(false);
        store.close();

        return result;
    }

    private static String getTextAndAttachmentsFromMessage(Part part, List<Attachment> attachments) throws Exception {
        if (part.isMimeType("text/plain")) {
            return (String) part.getContent();
        } else if (part.isMimeType("text/html")) {
            String html = (String) part.getContent();
            return Jsoup.parse(html).text();
        } else if (part.isMimeType("multipart/*")) {
            Multipart multipart = (Multipart) part.getContent();
            StringBuilder result = new StringBuilder();

            for (int i = 0; i < multipart.getCount(); i++) {
                BodyPart bodyPart = multipart.getBodyPart(i);

                if (Part.ATTACHMENT.equalsIgnoreCase(bodyPart.getDisposition()) ||
                        Part.INLINE.equalsIgnoreCase(bodyPart.getDisposition())) {

                    String filename = MimeUtility.decodeText(bodyPart.getFileName());
                    String mimeType = bodyPart.getContentType();
                    int size = bodyPart.getSize();

                    attachments.add(new Attachment(filename, mimeType, size));

                } else {
                    String text = getTextAndAttachmentsFromMessage(bodyPart, attachments);
                    if (text != null) {
                        result.append(text).append("\n");
                    }
                }
            }
            return result.toString();
        }

        return "";
    }
}
