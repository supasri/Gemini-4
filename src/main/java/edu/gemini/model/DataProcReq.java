package edu.gemini.model;

// Abstract Class
public abstract class DataProcReq {
    private FileType fileType;
    private String fileQuality;

    public DataProcReq(FileType fileType, String fileQuality) {
        this.fileType = fileType;
        this.fileQuality = fileQuality;
    }

    public FileType getFileType() { return fileType; }
    public void setFileType(FileType fileType) { this.fileType = fileType; }

    public String getFileQuality() { return fileQuality; }
    public void setFileQuality(String fileQuality) { this.fileQuality = fileQuality; }
}
