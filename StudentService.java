package edu.ccrm.service;

import edu.ccrm.domain.Student;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Grade;

import java.util.List;

public interface StudentService {
    void addStudent(Student s);
    List<Student> listStudents();
    Student findByRegNo(String regNo);
    void enroll(String regNo, Enrollment e) throws Exception;
    void recordGrade(String regNo, String courseCode, Grade g) throws Exception;
}
