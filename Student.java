package edu.ccrm.domain;

import java.time.LocalDateTime;
import java.util.*;
import edu.ccrm.domain.Grade;

/**
 * Student class - demonstrates encapsulation and nested classes.
 */
public class Student extends Person {
    private String regNo;
    private boolean active = true;
    private final Map<String, Enrollment> enrollments = new LinkedHashMap<>();

    public Student(String regNo, String fullName, String email) {
        super(fullName, email);
        this.regNo = regNo;
        this.createdAt = LocalDateTime.now();
    }

    public String getRegNo() { return regNo; }
    public boolean isActive() { return active; }
    public void deactivate() { this.active = false; }

    public Collection<Enrollment> getEnrollments() { return enrollments.values(); }

    public void enroll(Enrollment e) {
        if (enrollments.containsKey(e.getCourse().getCode())) {
            throw new IllegalStateException("Already enrolled in " + e.getCourse().getCode());
        }
        enrollments.put(e.getCourse().getCode(), e);
    }

    public void unenroll(String courseCode) {
        enrollments.remove(courseCode);
    }

    public void recordGrade(String courseCode, Grade g) {
        Enrollment e = enrollments.get(courseCode);
        if (e != null) e.setGrade(g);
        else throw new IllegalStateException("No such enrollment: " + courseCode);
    }

    @Override
    public String profile() {
        StringBuilder sb = new StringBuilder();
        sb.append("Student: ").append(fullName).append(" (").append(regNo).append(")\n");
        sb.append("Email: ").append(email).append("\n");
        sb.append("Enrollments:\n");
        enrollments.values().forEach(en -> sb.append("  - ").append(en).append("\n"));
        return sb.toString();
    }

    // Inner class example: Transcript builder (non-static inner)
    public class TranscriptBuilder {
        public String build() {
            StringBuilder sb = new StringBuilder();
            sb.append("Transcript for ").append(fullName).append("\n");
            double totalPoints = 0;
            int totalCredits = 0;
            for (Enrollment en : enrollments.values()) {
                sb.append(en).append("\n");
                if (en.getGrade() != null) {
                    totalPoints += en.getGrade().getPoints() * en.getCourse().getCredits();
                    totalCredits += en.getCourse().getCredits();
                }
            }
            double gpa = totalCredits == 0 ? 0.0 : (totalPoints / totalCredits);
            sb.append(String.format("GPA: %.2f", gpa));
            return sb.toString();
        }
    }
}
