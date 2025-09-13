package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import models.Student;
import models.Instructor;
import models.Course;
import services.FileService;
import java.util.List;

public class AdminUI {
    private JFrame frame;
    private FileService fileService;

    public AdminUI() {
        fileService = new FileService();
        showUI();
    }

    public void showUI() {
        frame = new JFrame();
        JPanel panel = new JPanel();
        CartoonStyle.stylePanel(panel);

        String[] options = {
                "Add Student", "Add Instructor", "Add Course",
                "Delete Course", "Delete Student", "Delete Instructor",
                "View All Students", "View All Instructors", "View All Courses", "Exit"
        };

        for (String option : options) {
            JButton button = new JButton(option);
            CartoonStyle.styleButton(button);
            panel.add(button);
            button.addActionListener(getActionListener(option));
        }

        CartoonStyle.styleFrame(frame, "Admin Menu - Monsters, Inc.", 600, 500, panel);
        frame.setVisible(true);
    }

    private ActionListener getActionListener(String option) {
        return e -> {
            switch (option.trim()) {
                case "Add Student":
                    String studentInput = JOptionPane.showInputDialog(frame, "Enter ID,Name,Email,Password (comma-separated):");
                    if (studentInput == null) return;
                    String[] studentData = studentInput.split(",");
                    if (studentData.length != 4) {
                        JOptionPane.showMessageDialog(frame, "Invalid input!");
                        return;
                    }
                    fileService.addStudent(new Student(studentData[0].trim(), studentData[1].trim(), studentData[2].trim(), studentData[3].trim()));
                    JOptionPane.showMessageDialog(frame, "Student added.");
                    break;

                case "Add Instructor":
                    String instructorInput = JOptionPane.showInputDialog(frame, "Enter ID,Name,Email,Password (comma-separated):");
                    if (instructorInput == null) return;
                    String[] instructorData = instructorInput.split(",");
                    if (instructorData.length != 4) {
                        JOptionPane.showMessageDialog(frame, "Invalid input!");
                        return;
                    }
                    fileService.addInstructor(new Instructor(instructorData[0].trim(), instructorData[1].trim(), instructorData[2].trim(), instructorData[3].trim()));
                    JOptionPane.showMessageDialog(frame, "Instructor added.");
                    break;

                case "Add Course":
                    String courseInput = JOptionPane.showInputDialog(frame, "Enter Code,Name,Desc,StartDate,EndDate,Duration,Price:");
                    if (courseInput == null) return;
                    String[] courseData = courseInput.split(",");
                    if (courseData.length != 7) {
                        JOptionPane.showMessageDialog(frame, "Invalid input!");
                        return;
                    }
                    try {
                        int duration = Integer.parseInt(courseData[5].trim());
                        double price = Double.parseDouble(courseData[6].trim());
                        fileService.addCourse(new Course(
                                courseData[0].trim(), courseData[1].trim(), courseData[2].trim(),
                                courseData[3].trim(), courseData[4].trim(), duration, price
                        ));
                        JOptionPane.showMessageDialog(frame, "Course added.");
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(frame, "Invalid duration or price.");
                    }
                    break;

                case "Delete Course":
                    String courseCode = JOptionPane.showInputDialog(frame, "Enter course code:");
                    if (courseCode == null || courseCode.trim().isEmpty()) return;
                    if (fileService.deleteCourse(courseCode.trim())) {
                        JOptionPane.showMessageDialog(frame, "Course deleted.");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Course not found.");
                    }
                    break;

                case "Delete Student":
                    String studentId = JOptionPane.showInputDialog(frame, "Enter student ID:");
                    if (studentId == null || studentId.trim().isEmpty()) return;
                    if (fileService.deleteStudent(studentId.trim())) {
                        JOptionPane.showMessageDialog(frame, "Student deleted.");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Student not found.");
                    }
                    break;

                case "Delete Instructor":
                    String instructorId = JOptionPane.showInputDialog(frame, "Enter instructor ID:");
                    if (instructorId == null || instructorId.trim().isEmpty()) return;
                    if (fileService.deleteInstructor(instructorId.trim())) {
                        JOptionPane.showMessageDialog(frame, "Instructor deleted.");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Instructor not found.");
                    }
                    break;

                case "View All Students":
                    List<Student> students = fileService.getAllStudents();
                    if (students.isEmpty()) {
                        JOptionPane.showMessageDialog(frame, "No students found.");
                    } else {
                        StringBuilder sb = new StringBuilder();
                        for (Student s : students) {
                            sb.append("ID: ").append(s.getId()).append(", Name: ").append(s.getName())
                                    .append(", Email: ").append(s.getEmail()).append("\n");
                        }
                        JOptionPane.showMessageDialog(frame, sb.toString());
                    }
                    break;

                case "View All Instructors":
                    List<Instructor> instructors = fileService.getAllInstructor();
                    if (instructors.isEmpty()) {
                        JOptionPane.showMessageDialog(frame, "No instructors found.");
                    } else {
                        StringBuilder sb = new StringBuilder();
                        for (Instructor i : instructors) {
                            sb.append("ID: ").append(i.getId()).append(", Name: ").append(i.getName())
                                    .append(", Email: ").append(i.getEmail()).append("\n");
                        }
                        JOptionPane.showMessageDialog(frame, sb.toString());
                    }
                    break;

                case "View All Courses":
                    List<Course> courses = fileService.getAllCourses();
                    if (courses.isEmpty()) {
                        JOptionPane.showMessageDialog(frame, "No courses found.");
                    } else {
                        StringBuilder sb = new StringBuilder();
                        for (Course c : courses) {
                            sb.append("Code: ").append(c.getCode()).append(", Name: ").append(c.getName())
                                    .append(", Duration: ").append(c.getDurationInDays()).append(" days")
                                    .append(", Price: $").append(c.getPrice()).append("\n");
                        }
                        JOptionPane.showMessageDialog(frame, sb.toString());
                    }
                    break;

                case "Exit":
                    Window adminWindow = SwingUtilities.getWindowAncestor((Component) e.getSource());
                    if (adminWindow != null) {
                        adminWindow.dispose();
                    }
                    break;
            }
        };
    }
}
