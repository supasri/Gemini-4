package edu.gemini.model;

import java.util.ArrayList;
import java.util.List;

public class Astronomer extends AbstractAstronomer {
    private String department;
    private String name;

    public Astronomer(String name, String department) {

        this.name = name;
        this.department = department;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
}