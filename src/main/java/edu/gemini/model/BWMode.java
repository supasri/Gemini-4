package edu.gemini.model;

public class BWMode extends DataProcReq {
    private double contrast;
    private double exposure;

    public BWMode(FileType fileType, String fileQuality, double contrast, double exposure) {
        super(fileType, fileQuality);
        this.contrast = contrast;
        this.exposure = exposure;
    }

    public double getContrast() { return contrast; }
    public void setContrast(double contrast) { this.contrast = contrast; }
}