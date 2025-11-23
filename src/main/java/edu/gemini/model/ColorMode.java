package edu.gemini.model;

public class ColorMode extends DataProcReq {
    private String colorType;
    private double contrast;
    private double brightness;
    private double saturation;
    private double exposure;
    private double luminance;
    private double hue;

    public ColorMode(FileType fileType, String fileQuality, String colorType, double contrast, double brightness, double saturation) {
        super(fileType, fileQuality);
        this.colorType = colorType;
        this.contrast = contrast;
        this.brightness = brightness;
        this.saturation = saturation;
    }

    // Getters and Setters needed for implementation
    public String getColorType() { return colorType; }
    public void setColorType(String colorType) { this.colorType = colorType; }

}
