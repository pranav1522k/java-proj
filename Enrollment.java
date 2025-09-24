package edu.ccrm.domain;

import java.time.LocalDateTime;

public class Enrollment {
    private final Course course;
    private final LocalDateTime enrolledAt;
    private Grade grade;

    public Enrollment(Course course) {
        this.course = course;
        this.enrolledAt = LocalDateTime.now();
    }

    public Course getCourse() { return course; }
    public LocalDateTime getEnrolledAt() { return enrolledAt; }
    public Grade getGrade() { return grade; }
    public void setGrade(Grade g) { this.grade = g; }

    @Override
    public String toString() {
        return course.getCode() + " (" + course.getTitle() + ") - Grade: " + (grade==null?"N/A":grade);
    }
}
