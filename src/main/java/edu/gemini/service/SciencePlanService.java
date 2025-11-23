package edu.gemini.service;

import edu.gemini.model.*;
import java.util.List;
import java.util.ArrayList;

public class SciencePlanService {
    // จำลอง Database ด้วย List
    private static List<SciencePlan> sciencePlanDB = new ArrayList<>();

    public String validateAndSave(SciencePlan plan) {
        // 1. Check Required Fields
        if (plan.getPlanName() == null || plan.getFunding() <= 0 || plan.getStartDate() == null) {
            return "Error: Please complete all required fields";
        }

        // 2. Check Data Dependencies (Polymorphism Check)
        if (plan.getDataProcReq() == null) {
            return "Error: Complete required fields for selected mode";
        }

        // 3. Check Dates
        if (plan.getEndDate().before(plan.getStartDate())) {
            return "Error: Start date cannot be after end date";
        }

        // 4. Check Target in Catalogue (ใช้ไฟล์ StarSystem ของอาจารย์)
        boolean found = false;
        if (plan.getStarSystemType() == StarSystemType.CONSTELLATIONS) {
            for (StarSystem.CONSTELLATIONS c : StarSystem.CONSTELLATIONS.values()) {
                if (c.engName.equalsIgnoreCase(plan.getTargetName())) {
                    found = true;
                    break;
                }
            }
            if (!found) return "Error: Selected target not found in catalogue";
        }

        // 5. Check Duplicate Name
        for (SciencePlan existing : sciencePlanDB) {
            if (existing.getPlanName().equalsIgnoreCase(plan.getPlanName())) {
                return "Error: Plan name already exists";
            }
        }

        // If all pass -> Save
        plan.setStatus(PlanStatus.CREATED);
        sciencePlanDB.add(plan);
        return "SUCCESS";
    }

    public SciencePlan saveAsDraft(SciencePlan plan) {
        plan.setStatus(PlanStatus.INCOMPLETE);
        sciencePlanDB.add(plan);
        return plan;
    }

    public List<SciencePlan> getAllSciencePlans() {
        return sciencePlanDB;
    }

    // Helper for submission
    public SciencePlan getPlanByNo(int planNo) {
        for(SciencePlan sp : sciencePlanDB) {
            if(sp.getPlanNo() == planNo) return sp;
        }
        return null;
    }

    public String submitPlan(int planNo) {
        SciencePlan sp = getPlanByNo(planNo);
        if(sp == null) return "Plan not found";

        if(sp.getStatus() == PlanStatus.TESTED) {
            sp.setStatus(PlanStatus.SUBMITTED);
            return "SUCCESS";
        } else if (sp.getStatus() == PlanStatus.CREATED) {
            return "Please test the plan first";
        } else {
            return "Plan is " + sp.getStatus();
        }
    }
}