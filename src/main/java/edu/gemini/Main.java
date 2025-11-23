package edu.gemini;

import edu.gemini.model.Astronomer;
import edu.gemini.model.SciencePlan;
import edu.gemini.model.StarSystemType;
import edu.gemini.model.DataProcReq;
import edu.gemini.model.FileType;
import edu.gemini.model.ColorMode;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        OCS ocs = new OCS();

        Astronomer as = new Astronomer("Dr. Somchai", "Physics Dept");

        SciencePlan sp = new SciencePlan();
        sp.setPlanName("Test Plan Alpha");
        sp.setFunding(10000.0);
        sp.setObjective("To study Andromeda");
        sp.setStartDate(new Date());
        sp.setEndDate(new Date(System.currentTimeMillis() + 86400000)); // วันพรุ่งนี้
        sp.setStarSystemType(StarSystemType.CONSTELLATIONS);
        sp.setTargetName("Andromeda"); // ต้องตรงกับ Enum ของอาจารย์

        // สร้าง DataProcReq (จำเป็นสำหรับ Validation)
        DataProcReq req = new ColorMode(FileType.PNG, "Fine", "Color", 10.0, 10.0, 10.0);
        sp.setDataProcReq(req);

        // 3. เรียกใช้ OCS (ต้องส่ง 2 ค่าตาม Interface)
        System.out.println("Result: " + ocs.createSciencePlan(sp, as));

        // ทดสอบ Submit
        System.out.println("Test Result: " + ocs.testSciencePlan(sp)); // เปลี่ยนสถานะเป็น TESTED
        System.out.println("Submit Result: " + ocs.submitSciencePlan(sp, as)); // ลอง Submit
    }
}