package edu.ccrm.service;

import edu.ccrm.config.DataStore;
import edu.ccrm.domain.Student;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Grade;
import java.util.*;
import java.util.stream.Collectors;

public class StudentServiceImpl implements StudentService {
    private final DataStore ds = DataStore.getInstance();

    @Override
    public void addStudent(Student s) {
        ds.getStudents().put(s.getRegNo(), s);
    }

    @Override
    public List<Student> listStudents() {
        return new ArrayList<>(ds.getStudents().values());
    }

    @Override
    public Student findByRegNo(String regNo) {
        return ds.getStudents().get(regNo);
    }

    @Override
    public void enroll(String regNo, Enrollment e) throws Exception {
        Student s = findByRegNo(regNo);
        if (s == null) throw new IllegalArgumentException("Unknown student: " + regNo);
        // business rule: max 24 credits (simple demo)
        int currentCredits = s.getEnrollments().stream().mapToInt(en -> en.getCourse().getCredits()).sum();
        if (currentCredits + e.getCourse().getCredits() > 24) {
            throw new Exception("Max credit limit exceeded");
        }
        s.enroll(e);
    }

    @Override
    public void recordGrade(String regNo, String courseCode, Grade g) throws Exception {
        Student s = findByRegNo(regNo);
        if (s == null) throw new IllegalArgumentException("Unknown student: " + regNo);
        s.recordGrade(courseCode, g);
    }
}
