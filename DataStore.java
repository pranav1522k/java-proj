package edu.ccrm.config;

import edu.ccrm.domain.Student;
import edu.ccrm.domain.Course;
import java.util.*;
/**
 * In-memory datastore used for demo purposes.
 * Demonstrates Singleton pattern.
 */
public class DataStore {
    private static DataStore instance;
    private final Map<String, Student> studentsByReg = new LinkedHashMap<>();
    private final Map<String, Course> coursesByCode = new LinkedHashMap<>();

    private DataStore() {}

    public static synchronized DataStore getInstance() {
        if (instance == null) instance = new DataStore();
        return instance;
    }

    public Map<String, Student> getStudents() { return studentsByReg; }
    public Map<String, Course> getCourses() { return coursesByCode; }
}
