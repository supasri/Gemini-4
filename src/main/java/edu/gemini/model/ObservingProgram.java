package edu.gemini.model;

public class ObservingProgram extends AbstractObservingProgram {
    private TelescopeLocation loc;
    private String opticsPrimary;
    private double fStop;
    private double opticsSecondaryRMS;
    private double scienceFoldMirrorDegree;
    private String scienceFoldMirrorType;
    private int moduleContent;
    private String calibrationUnit;
    private String lightType;

    private SciencePlan sciencePlan;

    public ObservingProgram() {}

    public String getOpticsPrimary() { return opticsPrimary; }
    public void setOpticsPrimary(String opticsPrimary) { this.opticsPrimary = opticsPrimary; }

    public double getfStop() { return fStop; }
    public void setfStop(double fStop) { this.fStop = fStop; } // ตัวนี้แหละที่ขาดไป!

    public SciencePlan getSciencePlan() { return sciencePlan; }
    public void setSciencePlan(SciencePlan sciencePlan) { this.sciencePlan = sciencePlan; }

    public TelescopeLocation getLoc() { return loc; }
    public void setLoc(TelescopeLocation loc) { this.loc = loc; }

    public void setSciencePlan(edu.gemini.SciencePlan sp) {
    }
}