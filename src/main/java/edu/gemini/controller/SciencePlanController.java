package edu.gemini.controller;

import edu.gemini.model.*;
import edu.gemini.service.SciencePlanService;
import java.util.List;

public class SciencePlanController {
    private SciencePlanService service = new SciencePlanService();

    // อันนี้คืออันที่ถูกต้อง (ใช้ model.SciencePlan)
    public String createSciencePlan(SciencePlan plan) {
        return service.validateAndSave(plan);
    }

    public String submitSciencePlan(int planNo) {
        return service.submitPlan(planNo);
    }

    public List<SciencePlan> getAllSciencePlans() {
        return service.getAllSciencePlans();
    }
}