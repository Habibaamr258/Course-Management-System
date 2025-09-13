// StudentUI with Monsters, Inc. cartoon-style design applied
package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import models.Student;
import models.Course;
import services.FileService;
import java.util.List;

public class StudentUI {
    private JFrame frame;
    private FileService fileService;
    public static Student currentStudent;

    public StudentUI() {
        fileService = new FileService();
        showUI();
    }

    public void showUI() {
        if (currentStudent == null) {
            JOptionPane.showMessageDialog(null, "Error: Student not logged in!");
            return;
        }

        frame = new JFrame();
        JPanel panel = new JPanel();
        CartoonStyle.stylePanel(panel);

        String[] options = {
                "View Grade for Course",
                "Update My Info",
                "View All Courses",
                "Submit Survey",
                "Exit"
        };

        for (String option : options) {
            JButton button = new JButton(option);
            CartoonStyle.styleButton(button);
            panel.add(button);
            button.addActionListener(getActionListener(option));
        }

        CartoonStyle.styleFrame(frame, "Student Menu - Monsters, Inc.", 500, 400, panel);
        frame.setVisible(true);
    }

    private ActionListener getActionListener(String option) {
        return e -> {
            switch (option.trim()) {
                case "View Grade for Course":
                    viewGradeForCourse();
                    break;
                case "Update My Info":
                    updateMyInfo();
                    break;
                case "View All Courses":
                    viewAllCourses();
                    break;
                case "Submit Survey":
                    submitSurvey();
                    break;
                case "Exit":
                    Window studentWindow = SwingUtilities.getWindowAncestor((Component) e.getSource());
                    if (studentWindow != null) {
                        studentWindow.dispose();
                    }
                    break;
            }
        };
    }

    private void viewGradeForCourse() {
        String courseCode = JOptionPane.showInputDialog(frame, "Enter course code:");
        if (courseCode == null || courseCode.trim().isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Course code cannot be empty.");
            return;
        }

        Double grade = fileService.getGradeForCourse(currentStudent.getId(), courseCode.trim());
        if (grade != null) {
            JOptionPane.showMessageDialog(frame, "Your grade in " + courseCode + " is: " + grade);
        } else {
            JOptionPane.showMessageDialog(frame, "No grade found for course " + courseCode);
        }
    }

    private void updateMyInfo() {
        String input = JOptionPane.showInputDialog(frame, "Enter NewName,NewEmail,NewPassword (comma-separated):");
        if (input == null) return;

        String[] info = input.split(",");
        if (info.length != 3) {
            JOptionPane.showMessageDialog(frame, "Invalid input! Please enter name,email,password.");
            return;
        }

        currentStudent.setName(info[0].trim());
        currentStudent.setEmail(info[1].trim());
        currentStudent.setPassword(info[2].trim());

        if (fileService.updateStudent(currentStudent)) {
            JOptionPane.showMessageDialog(frame, "Info updated successfully.");
            frame.setTitle("Student Menu - " + currentStudent.getName());
        } else {
            JOptionPane.showMessageDialog(frame, "Failed to update info.");
        }
    }

    private void viewAllCourses() {
        List<Course> courses = fileService.getAllCourses();
        if (courses.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No courses found.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (Course c : courses) {
            sb.append("Code: ").append(c.getCode())
                    .append(", Name: ").append(c.getName())
                    .append(", Duration: ").append(c.getDurationInDays()).append(" days")
                    .append(", Price: $").append(c.getPrice()).append("\n");
        }
        JOptionPane.showMessageDialog(frame, sb.toString());
    }

    private void submitSurvey() {
        String input = JOptionPane.showInputDialog(frame, "Enter CourseCode,Feedback (comma-separated):");
        if (input == null) return;

        String[] data = input.split(",", 2);
        if (data.length != 2) {
            JOptionPane.showMessageDialog(frame, "Invalid input. Use format: CourseCode,Feedback");
            return;
        }

        String courseCode = data[0].trim();
        String feedback = data[1].trim();

        if (fileService.submitSurvey(currentStudent.getId(), courseCode, feedback)) {
            JOptionPane.showMessageDialog(frame, "Survey submitted successfully.");
        } else {
            JOptionPane.showMessageDialog(frame, "Failed to submit survey.");
        }
    }
}
