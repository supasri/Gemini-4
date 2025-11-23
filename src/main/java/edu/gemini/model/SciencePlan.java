package edu.gemini.model;

import java.util.Date;

public class SciencePlan extends AbstractSciencePlan {
    private String planName;
    private String objective;
    private double funding;
    private Date startDate;
    private Date endDate;
    private TelescopeLocation telescopeLocation;
    private StarSystemType starSystemType;
    private String targetName;
    private DataProcReq dataProcReq;

    // Fields สำคัญที่ต้องมี
    private PlanStatus status;
    private int planNo;
    private String creator;

    public SciencePlan() {
        this.status = PlanStatus.CREATED;
    }

    // --- Methods ที่ OCS เรียกใช้ (แก้ Error) ---
    public PlanStatus getStatus() { return status; }
    public void setStatus(PlanStatus status) { this.status = status; }

    public int getPlanNo() { return planNo; }
    public void setPlanNo(int planNo) { this.planNo = planNo; }

    public String getCreator() { return creator; }
    public void setCreator(String creator) { this.creator = creator; }

    // --- Getters & Setters อื่นๆ ---
    public String getPlanName() { return planName; }
    public void setPlanName(String planName) { this.planName = planName; }
    public String getObjective() { return objective; }
    public void setObjective(String objective) { this.objective = objective; }
    public double getFunding() { return funding; }
    public void setFunding(double funding) { this.funding = funding; }
    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }
    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }
    public TelescopeLocation getTelescopeLocation() { return telescopeLocation; }
    public void setTelescopeLocation(TelescopeLocation telescopeLocation) { this.telescopeLocation = telescopeLocation; }
    public StarSystemType getStarSystemType() { return starSystemType; }
    public void setStarSystemType(StarSystemType starSystemType) { this.starSystemType = starSystemType; }
    public String getTargetName() { return targetName; }
    public void setTargetName(String targetName) { this.targetName = targetName; }
    public DataProcReq getDataProcReq() { return dataProcReq; }
    public void setDataProcReq(DataProcReq dataProcReq) { this.dataProcReq = dataProcReq; }
}