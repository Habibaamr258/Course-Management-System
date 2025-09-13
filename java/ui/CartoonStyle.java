package ui;

import javax.swing.*;
import java.awt.*;

public class CartoonStyle {

    public static void styleButton(JButton button) {
        button.setFont(new Font("Comic Sans MS", Font.BOLD, 14));
        button.setBackground(new Color(102, 204, 255));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
    }

    public static void stylePanel(JPanel panel) {
        panel.setOpaque(false);
        panel.setLayout(new GridLayout(10, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    }

    public static void styleFrame(JFrame frame, String title, int width, int height, JPanel panel) {
        frame.setTitle(title);
        frame.setSize(width, height);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel background = new JLabel(new ImageIcon("new ImageIcon(\"images/monsters_background.webp\")"));
        background.setLayout(new BorderLayout());
        background.add(panel, BorderLayout.CENTER);

        frame.setContentPane(background);
    }

    public static JLabel createStyledLabel(String text, int size, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Comic Sans MS", Font.BOLD, size));
        label.setForeground(color);
        return label;
    }
}
