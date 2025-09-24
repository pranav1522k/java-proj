package edu.ccrm.service;

import edu.ccrm.config.DataStore;
import edu.ccrm.domain.Course;
import java.util.*;
import java.util.stream.Collectors;

public class CourseServiceImpl implements CourseService {
    private final DataStore ds = DataStore.getInstance();

    @Override
    public void addCourse(Course c) {
        ds.getCourses().put(c.getCode(), c);
    }

    @Override
    public List<Course> listCourses() {
        return new ArrayList<>(ds.getCourses().values());
    }

    @Override
    public Course findByCode(String code) {
        return ds.getCourses().get(code);
    }
}
