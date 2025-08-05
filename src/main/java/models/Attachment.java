package models;

public class Attachment {
    private String filename;
    private String mimeType;
    private int size;

    public Attachment(String filename, String mimeType, int size) {
        this.filename = filename;
        this.mimeType = mimeType;
        this.size = size;
    }

    public String getFilename() { return filename; }
    public void setFilename(String filename) { this.filename = filename; }

    public String getMimeType() { return mimeType; }
    public void setMimeType(String mimeType) { this.mimeType = mimeType; }

    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }
}
