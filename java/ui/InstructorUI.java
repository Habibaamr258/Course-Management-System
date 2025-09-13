package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import models.Instructor;
import services.FileService;

public class InstructorUI {
    public static Instructor currentInstructor;
    private JFrame frame;
    private FileService fileService;

    public InstructorUI() {
        fileService = new FileService();
        showUI();
    }

    public void showUI() {
        frame = new JFrame();
        JPanel panel = new JPanel();
        CartoonStyle.stylePanel(panel);

        String[] options = {"Add Grade for Student", "Exit"};
        for (String option : options) {
            JButton button = new JButton(option);
            CartoonStyle.styleButton(button);
            panel.add(button);
            button.addActionListener(getActionListener(option));
        }

        CartoonStyle.styleFrame(frame, "Instructor Menu - Monsters, Inc.", 400, 300, panel);
        frame.setVisible(true);
    }

    private ActionListener getActionListener(String option) {
        return e -> {
            switch (option) {
                case "Add Grade for Student":
                    try {
                        String input = JOptionPane.showInputDialog(frame, "Enter StudentID,CourseCode,Grade (comma-separated):");
                        if (input == null) return;

                        String[] gradeData = input.split(",");
                        if (gradeData.length != 3) {
                            JOptionPane.showMessageDialog(frame, "Please enter exactly 3 values separated by commas.");
                            return;
                        }

                        String studentId = gradeData[0].trim();
                        String courseCode = gradeData[1].trim();
                        String gradeStr = gradeData[2].trim();

                        if (!fileService.studentExists(studentId)) {
                            JOptionPane.showMessageDialog(frame, "Student ID does not exist.");
                            return;
                        }

                        if (!fileService.courseExists(courseCode)) {
                            JOptionPane.showMessageDialog(frame, "Course code does not exist.");
                            return;
                        }

                        double grade = Double.parseDouble(gradeStr);
                        fileService.addGrade(studentId, courseCode, grade);
                        JOptionPane.showMessageDialog(frame, "Grade added!");
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(frame, "Grade must be a valid number.");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
                    }
                    break;

                case "Exit":
                    frame.dispose();
                    System.exit(0);
                    break;
            }
        };
    }
}
