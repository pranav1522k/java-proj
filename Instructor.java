package edu.ccrm.domain;

public class Instructor extends Person {
    private String employeeId;
    public Instructor(String employeeId, String fullName, String email) {
        super(fullName, email);
        this.employeeId = employeeId;
    }

    public String getEmployeeId() { return employeeId; }

    @Override
    public String profile() {
        return "Instructor: " + fullName + " (" + employeeId + ")\nEmail: " + email;
    }
}
