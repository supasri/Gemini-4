package edu.gemini.service;

import edu.gemini.model.*;
import java.util.ArrayList;
import java.util.List;

public class ObservingProgramService {
    private static final List<ObservingProgram> opDB = new ArrayList<>();

    public List<SciencePlan> getValidatedPlans(List<SciencePlan> allPlans) {
        List<SciencePlan> validated = new ArrayList<>();
        for (SciencePlan sp : allPlans) {
            if (sp.getStatus() == PlanStatus.VALIDATED) {
                validated.add(sp);
            }
        }
        return validated;
    }

    public String createObservingProgram(ObservingProgram op) {

        if (op.getSciencePlan() == null) return "Error: No Science Plan selected";

        if (op.getOpticsPrimary() == null || op.getOpticsPrimary().isEmpty()) {
            return "Error: Please enter necessary information";
        }

        opDB.add(op);
        return "SUCCESS";
    }

    public List<ObservingProgram> getAllObservingPrograms() {
        return opDB;
    }
}