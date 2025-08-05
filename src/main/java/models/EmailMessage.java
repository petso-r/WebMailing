package models;

import java.util.List;

public class EmailMessage {
    private String from;
    private String subject;
    private String content;
    private List<Attachment> attachments;

    public EmailMessage(String from, String subject, String content, List<Attachment> attachments) {
        this.from = from;
        this.subject = subject;
        this.content = content;
        this.attachments = attachments;
    }

    public String getFrom() { return from; }
    public void setFrom(String from) { this.from = from; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public List<Attachment> getAttachments() { return attachments; }
    public void setAttachments(List<Attachment> attachments) { this.attachments = attachments; }
}
