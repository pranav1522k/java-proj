package edu.ccrm.cli;

import edu.ccrm.config.AppConfig;
import edu.ccrm.config.DataStore;
import edu.ccrm.domain.*;
import edu.ccrm.io.ImportExportService;
import edu.ccrm.io.BackupService;
import edu.ccrm.service.*;
import edu.ccrm.exception.*;

import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;
import java.nio.file.Path;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentServiceImpl();
    private static final CourseService courseService = new CourseServiceImpl();
    private static final ImportExportService ioService = new ImportExportService();
    private static final BackupService backupService = new BackupService();

    public static void main(String[] args) {
        System.out.println("CCRM - Campus Course & Records Manager (Demo)");
        AppConfig cfg = AppConfig.getInstance();
        System.out.println("Data folder (suggested): " + cfg.getDataFolder());

        mainLoop:
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> importStudents();
                case "2" -> importCourses();
                case "3" -> listStudents();
                case "4" -> listCourses();
                case "5" -> enrollStudent();
                case "6" -> recordGrade();
                case "7" -> exportData();
                case "8" -> backup();
                case "0" -> { System.out.println("Exiting..."); break mainLoop; }
                default -> System.out.println("Unknown option");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== MENU ===");
        System.out.println("1: Import students (CSV)");
        System.out.println("2: Import courses (CSV)");
        System.out.println("3: List students");
        System.out.println("4: List courses");
        System.out.println("5: Enroll student in course");
        System.out.println("6: Record grade");
        System.out.println("7: Export data");
        System.out.println("8: Backup exports");
        System.out.println("0: Exit");
        System.out.print("Choose: ");
    }

    private static void importStudents() {
        try {
            System.out.print("Path to students CSV (or press Enter for sample): ");
            String p = scanner.nextLine().trim();
            Path path = p.isEmpty() ? Paths.get("sample_data/students.csv") : Paths.get(p);
            ioService.importStudents(path);
            System.out.println("Imported students (total now): " + studentService.listStudents().size());
        } catch (Exception e) { System.err.println("Import failed: " + e.getMessage()); }
    }

    private static void importCourses() {
        try {
            System.out.print("Path to courses CSV (or press Enter for sample): ");
            String p = scanner.nextLine().trim();
            Path path = p.isEmpty() ? Path.of("sample_data/courses.csv") : Path.of(p);
            ioService.importCourses(path);
            System.out.println("Imported courses (total now): " + courseService.listCourses().size());
        } catch (Exception e) { System.err.println("Import failed: " + e.getMessage()); }
    }

    private static void listStudents() {
        List<Student> list = studentService.listStudents();
        if (list.isEmpty()) { System.out.println("No students"); return; }
        list.forEach(s -> System.out.println(s.profile()));
    }

    private static void listCourses() {
        List<Course> list = courseService.listCourses();
        if (list.isEmpty()) { System.out.println("No courses"); return; }
        list.forEach(c -> System.out.println(c));
    }

    private static void enrollStudent() {
        try {
            System.out.print("Student regNo: ");
            String reg = scanner.nextLine().trim();
            System.out.print("Course code: ");
            String code = scanner.nextLine().trim();
            Course c = courseService.findByCode(code);
            if (c == null) { System.out.println("No such course"); return; }
            Enrollment e = new Enrollment(c);
            studentService.enroll(reg, e);
            System.out.println("Enrolled successfully");
        } catch (Exception ex) {
            System.err.println("Enroll failed: " + ex.getMessage());
        }
    }

    private static void recordGrade() {
        try {
            System.out.print("Student regNo: ");
            String reg = scanner.nextLine().trim();
            System.out.print("Course code: ");
            String code = scanner.nextLine().trim();
            System.out.print("Grade (S,A,B,C,D,E,F): ");
            String g = scanner.nextLine().trim().toUpperCase();
            Grade grade = Grade.valueOf(g);
            studentService.recordGrade(reg, code, grade);
            System.out.println("Recorded");
        } catch (Exception ex) {
            System.err.println("Record grade failed: " + ex.getMessage());
        }
    }

    private static void exportData() {
        try {
            Path out = Path.of("exports");
            ioService.exportData(out);
            System.out.println("Exported to " + out.toAbsolutePath());
        } catch (Exception e) {
            System.err.println("Export failed: " + e.getMessage());
        }
    }

    private static void backup() {
        try {
            Path exports = Path.of("exports");
            Path backups = Path.of("backups");
            if (!exports.toFile().exists()) {
                System.out.println("No exports folder found. Run export first.");
                return;
            }
            var dest = backupService.backup(exports, backups);
            long size = backupService.computeSize(dest);
            System.out.println("Backup created at " + dest + " (size bytes: " + size + ")");
        } catch (Exception e) {
            System.err.println("Backup failed: " + e.getMessage());
        }
    }
}
