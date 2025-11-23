package edu.gemini.controller;

import edu.gemini.model.*;
import edu.gemini.service.ObservingProgramService;
import java.util.List;

public class ObservingProgramController {
    private ObservingProgramService service = new ObservingProgramService();

    public List<SciencePlan> getValidatedSciencePlans(List<SciencePlan> allPlans) {
        return service.getValidatedPlans(allPlans);
    }

    public String createObservingProgram(ObservingProgram op) {
        return service.createObservingProgram(op);
    }
}