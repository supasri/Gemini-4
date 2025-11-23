package edu.gemini;

import edu.gemini.model.*;
import edu.gemini.controller.SciencePlanController;
import edu.gemini.controller.ObservingProgramController;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;

// ใช้ import edu.gemini.model.* แล้ว ไม่ต้องพิมพ์ edu.gemini.model. นำหน้า
public class OCS implements GeminiAPI<SciencePlan, ObservingProgram, ObservingProgramConfigs, AstronomicalData, Astronomer, ScienceObserver> {

    private SciencePlanController spController = new SciencePlanController();
    private ObservingProgramController opController = new ObservingProgramController();

    @Override
    public ArrayList<SciencePlan> getAllSciencePlans() {
        return new ArrayList<>(spController.getAllSciencePlans());
    }

    @Override
    public SciencePlan getSciencePlanByNo(int planNo) {
        for (SciencePlan sp : spController.getAllSciencePlans()) {
            if (sp.getPlanNo() == planNo) {
                return sp;
            }
        }
        return null;
    }

    // เหลือ createSciencePlan อันเดียวพอ
    @Override
    public String createSciencePlan(SciencePlan sciencePlan, Astronomer an) {
        sciencePlan.setCreator(an.getName());
        return spController.createSciencePlan(sciencePlan);
    }

    @Override
    public String submitSciencePlan(SciencePlan sciencePlan, Astronomer an) {
        return spController.submitSciencePlan(sciencePlan.getPlanNo());
    }

    @Override
    public boolean updateSciencePlanStatus(int planno, AbstractSciencePlan.STATUS stssp) {
        SciencePlan sp = getSciencePlanByNo(planno);
        if (sp != null) {
            if (stssp == AbstractSciencePlan.STATUS.VALIDATED) {
                sp.setStatus(PlanStatus.VALIDATED);
            } else if (stssp == AbstractSciencePlan.STATUS.SUBMITTED) {
                sp.setStatus(PlanStatus.SUBMITTED);
            }
            return true;
        }
        return false;
    }

    @Override
    public String testSciencePlan(SciencePlan sciencePlan) {
        if (sciencePlan != null) {
            sciencePlan.setStatus(PlanStatus.TESTED);
            return "SUCCESS";
        }
        return "FAIL";
    }

    // --- Observing Program ---

    @Override
    public ObservingProgram createObservingProgram(AbstractSciencePlan sp, String opticsPrimary, double fStop, double opticsSecondaryRMS, double scienceFoldMirrorDegree, AbstractObservingProgramConfigs.FoldMirrorType scienceFoldMirrorType, int moduleContent, AbstractObservingProgramConfigs.CalibrationUnit calibrationUnit, AbstractObservingProgramConfigs.LightType lightType, AbstractTelePositionPair[] telePositionPair, ScienceObserver so) {

        ObservingProgram op = new ObservingProgram();
        // Cast AbstractSciencePlan -> SciencePlan (ของ model)
        if (sp instanceof SciencePlan) {
            op.setSciencePlan((SciencePlan) sp);
        }
        op.setOpticsPrimary(opticsPrimary);
        op.setfStop(fStop);

        String result = opController.createObservingProgram(op);

        if ("SUCCESS".equals(result)) {
            return op;
        }
        return null;
    }

    @Override
    public ObservingProgram validateSciencePlan(AbstractSciencePlan sp, ScienceObserver so) {
        if (sp instanceof SciencePlan) {
            ((SciencePlan) sp).setStatus(PlanStatus.VALIDATED);
        }
        return null;
    }

    // --- Empty Methods ---
    @Override public void deleteAllSciencePlans() {}
    @Override public boolean deleteSciencePlanByNo(int planNo) { return false; }
    @Override public String addUnavailableDate(Date datevalue) { return null; }
    @Override public String deleteUnavailableDate(Date datevalue) { return null; }
    @Override public ArrayList<Date> getAllObservationSchedule() { return null; }
    @Override public AstronomicalData getAstronomicalData(SciencePlan sciencePlan) throws IOException { return null; }
    @Override public AstronomicalData removeAstronomicalData(SciencePlan sciencePlan, int index) throws IOException { return null; }
    @Override public String accessTelescopeLiveView() throws IOException { return null; }
    @Override public String executeCommand(String command) { return null; }
    @Override public String getConfigurations() { return null; }
    @Override public boolean addConfiguration(String confFilePath) { return false; }
    @Override public boolean removeConfiguration(int confNo) { return false; }
    @Override public AbstractObservingProgramConfigs.FoldMirrorType[] getFoldMirrorTypes() { return new AbstractObservingProgramConfigs.FoldMirrorType[0]; }
    @Override public AbstractObservingProgramConfigs.CalibrationUnit[] getCalibrationUnits() { return new AbstractObservingProgramConfigs.CalibrationUnit[0]; }
    @Override public AbstractObservingProgramConfigs.LightType[] getLightTypes() { return new AbstractObservingProgramConfigs.LightType[0]; }
    @Override public boolean saveObservingProgram(AbstractObservingProgram op) { return false; }
    @Override public ObservingProgram getObservingProgramBySciencePlan(AbstractSciencePlan sp) { return null; }
    @Override public void getDefaultConfiguration() throws IOException {}
    @Override public void getCurrentConfiguration() throws IOException {}
    @Override public String updateConfiguration() throws FileNotFoundException { return null; }
}