import models.Student;
import models.Instructor;
import services.FileService;
import ui.AdminUI;
import ui.InstructorUI;
import ui.StudentUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
//fuckkkk
public class Main {
    private static JFrame frame;
    private static JTextField emailField;
    private static JPasswordField passwordField;
    private static JButton loginButton, exitButton;

    public static void main(String[] args) {
        frame = new JFrame("Monsters, Inc. - Course Login");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);

        // Cartoon Background
        JLabel background = new JLabel(new ImageIcon("images/monsters_background.webp"));
        background.setLayout(null);
        frame.setContentPane(background);

        // Title Label
        JLabel welcomeLabel = new JLabel("🎉 Welcome to Monsters, Inc. Course Portal 🎉");
        welcomeLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setBounds(60, 20, 500, 30);
        welcomeLabel.setHorizontalAlignment(JLabel.CENTER);
        background.add(welcomeLabel);

        // Email Label
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Comic Sans MS", Font.PLAIN, 16));
        emailLabel.setForeground(Color.WHITE);
        emailLabel.setBounds(100, 80, 150, 25);
        background.add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(250, 80, 200, 25);
        background.add(emailField);

        // Password Label
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Comic Sans MS", Font.PLAIN, 16));
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setBounds(100, 130, 150, 25);
        background.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(250, 130, 200, 25);
        background.add(passwordField);

        // Login Button
        loginButton = new JButton("🎬 Login");
        loginButton.setFont(new Font("Comic Sans MS", Font.BOLD, 14));
        loginButton.setBackground(new Color(102, 204, 255));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBounds(180, 190, 150, 35);
        loginButton.setFocusPainted(false);
        background.add(loginButton);

        // Exit Button
        exitButton = new JButton("🚪 Exit");
        exitButton.setFont(new Font("Comic Sans MS", Font.BOLD, 14));
        exitButton.setBackground(new Color(255, 102, 102));
        exitButton.setForeground(Color.WHITE);
        exitButton.setBounds(340, 190, 100, 35);
        exitButton.setFocusPainted(false);
        background.add(exitButton);

        // Login Action
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String email = emailField.getText().trim();
                String password = new String(passwordField.getPassword()).trim();

                if (email.equals("habiba@.com") && password.equals("habiba123")) {
                    AdminUI adminUI = new AdminUI();
                    adminUI.showUI();
                    frame.dispose();
                } else {
                    FileService fileService = new FileService();
                    Student student = FileService.loginStudent(email, password);
                    if (student != null) {
                        StudentUI.currentStudent = student;
                        StudentUI studentUI = new StudentUI();
                        studentUI.showUI();
                        frame.dispose();
                        return;
                    }

                    Instructor instructor = FileService.loginInstructor(email, password);
                    if (instructor != null) {
                        InstructorUI.currentInstructor = instructor;
                        InstructorUI instructorUI = new InstructorUI();
                        instructorUI.showUI();
                        frame.dispose();
                        return;
                    }

                    JOptionPane.showMessageDialog(frame, "Login failed. Invalid email or password.");
                }
            }
        });

        // Exit Action
        exitButton.addActionListener(e -> {
            frame.dispose();
            System.exit(0);
        });

        frame.setVisible(true);
    }
}
