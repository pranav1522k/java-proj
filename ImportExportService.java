package edu.ccrm.io;

import edu.ccrm.config.DataStore;
import edu.ccrm.domain.Student;
import edu.ccrm.domain.Course;
import edu.ccrm.domain.Semester;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.stream.Stream;

/**
 * Simple CSV import/export using NIO.2 and Streams.
 */
public class ImportExportService {
    private final DataStore ds = DataStore.getInstance();

    public void importStudents(Path csv) throws IOException {
        try (Stream<String> lines = Files.lines(csv, StandardCharsets.UTF_8)) {
            lines.skip(1).forEach(line -> {
                try {
                    String[] parts = line.split(",");
                    if (parts.length >= 6) {
                        Student s = new Student(parts[1].trim(), parts[2].trim(), parts[3].trim());
                        ds.getStudents().put(s.getRegNo(), s);
                    }
                } catch (Exception ex) {
                    // log and continue
                    System.err.println("Failed to parse student line: " + line);
                }
            });
        }
    }

    public void importCourses(Path csv) throws IOException {
        try (Stream<String> lines = Files.lines(csv, StandardCharsets.UTF_8)) {
            lines.skip(1).forEach(line -> {
                try {
                    String[] p = line.split(",");
                    if (p.length >= 6) {
                        Course c = new Course.Builder(p[0].trim())
                                .title(p[1].trim())
                                .credits(Integer.parseInt(p[2].trim()))
                                .instructor(p[3].trim())
                                .semester(Semester.valueOf(p[4].trim()))
                                .department(p[5].trim())
                                .build();
                        ds.getCourses().put(c.getCode(), c);
                    }
                } catch (Exception e) {
                    System.err.println("Failed to parse course line: " + line);
                }
            });
        }
    }

    public void exportData(Path outDir) throws IOException {
        if (!Files.exists(outDir)) Files.createDirectories(outDir);
        Path students = outDir.resolve("students_export.csv");
        Path courses  = outDir.resolve("courses_export.csv");
        Files.write(students, ("id,regNo,fullName,email,status,createdAt\n").getBytes(StandardCharsets.UTF_8));
        Files.write(courses, ("code,title,credits,instructor,semester,department\n").getBytes(StandardCharsets.UTF_8));
        ds.getStudents().values().forEach(s -> {
            try {
                String line = String.join(",", s.getId(), s.getRegNo(), s.getFullName(), s.getEmail(), s.isActive()?"ACTIVE":"INACTIVE", s.getCreatedAt().toString()) + "\n";
                Files.write(students, line.getBytes(StandardCharsets.UTF_8), StandardOpenOption.APPEND);
            } catch (Exception ex) {}
        });
        ds.getCourses().values().forEach(c -> {
            try {
                String line = String.join(",", c.getCode(), c.getTitle(), String.valueOf(c.getCredits()), c.getInstructor(), c.getSemester().name(), c.getDepartment()) + "\n";
                Files.write(courses, line.getBytes(StandardCharsets.UTF_8), StandardOpenOption.APPEND);
            } catch (Exception ex) {}
        });
    }
}
