package com.gym.app.ui;

import javax.swing.*;
import java.awt.*;

public class GymApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GymApp::createAndShowGUI);
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("🏋️ Gym Management System");
        frame.setSize(420, 520);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(245, 247, 250));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("GYM MANAGEMENT SYSTEM");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(new Color(44, 62, 80));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Manage your members professionally");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(127, 140, 141));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(title);
        panel.add(Box.createRigidArea(new Dimension(0, 8)));
        panel.add(subtitle);
        panel.add(Box.createRigidArea(new Dimension(0, 30)));

        panel.add(createButton("➕ Tambah Member", new Color(52, 152, 219)));
        panel.add(Box.createRigidArea(new Dimension(0, 12)));
        panel.add(createButton("📋 Lihat Member", new Color(46, 204, 113)));
        panel.add(Box.createRigidArea(new Dimension(0, 12)));
        panel.add(createButton("🔄 Aktivasi Member", new Color(241, 196, 15)));
        panel.add(Box.createRigidArea(new Dimension(0, 12)));
        panel.add(createButton("🚪 Keluar", new Color(231, 76, 60)));

        frame.add(panel);
        frame.setVisible(true);
    }

    private static JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);

        btn.addActionListener(e ->
                JOptionPane.showMessageDialog(null,
                        "Fitur \"" + text + "\" masih dalam pengembangan.",
                        "Info", JOptionPane.INFORMATION_MESSAGE)
        );
        return btn;
    }
}
