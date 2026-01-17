package com.gym.app.ui;

import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        // Set system look and feel
        try {
            // Try to use system look and feel
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());

            // Customize UI defaults for better appearance
            UIManager.put("Button.font", new Font("Segoe UI", Font.PLAIN, 13));
            UIManager.put("Label.font", new Font("Segoe UI", Font.PLAIN, 13));
            UIManager.put("TextField.font", new Font("Segoe UI", Font.PLAIN, 13));
            UIManager.put("ComboBox.font", new Font("Segoe UI", Font.PLAIN, 13));
            UIManager.put("Table.font", new Font("Segoe UI", Font.PLAIN, 13));
            UIManager.put("Menu.font", new Font("Segoe UI", Font.PLAIN, 13));

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Show splash screen
        showSplashScreen();

        // Run application on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });
    }

    private static void showSplashScreen() {
        JWindow splash = new JWindow();
        splash.setSize(450, 300);
        splash.setLocationRelativeTo(null);

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

                // Gradient background
                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(106, 17, 203),
                        getWidth(), getHeight(), new Color(37, 117, 252)
                );
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 0, 10, 0);

        // Icon
        JLabel icon = new JLabel("💪");
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 80));
        gbc.gridy = 0;
        panel.add(icon, gbc);

        // Title
        JLabel title = new JLabel("GYM MANAGEMENT SYSTEM");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        gbc.gridy = 1;
        panel.add(title, gbc);

        // Subtitle
        JLabel subtitle = new JLabel("Ultra Modern Edition");
        subtitle.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        subtitle.setForeground(new Color(255, 255, 255, 200));
        gbc.gridy = 2;
        panel.add(subtitle, gbc);

        // Loading label
        JLabel loading = new JLabel("Loading...");
        loading.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        loading.setForeground(new Color(255, 255, 255, 180));
        gbc.gridy = 3;
        gbc.insets = new Insets(30, 0, 10, 0);
        panel.add(loading, gbc);

        // Progress bar
        JProgressBar progressBar = new JProgressBar();
        progressBar.setIndeterminate(true);
        progressBar.setPreferredSize(new Dimension(300, 8));
        progressBar.setForeground(new Color(46, 204, 113));
        progressBar.setBackground(new Color(255, 255, 255, 50));
        progressBar.setBorderPainted(false);
        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 0, 0);
        panel.add(progressBar, gbc);

        // Version
        JLabel version = new JLabel("v2.0.0");
        version.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        version.setForeground(new Color(255, 255, 255, 150));
        gbc.gridy = 5;
        gbc.insets = new Insets(20, 0, 0, 0);
        panel.add(version, gbc);

        splash.add(panel);
        splash.setVisible(true);

        // Close splash after 2.5 seconds
        Timer timer = new Timer(2500, e -> splash.dispose());
        timer.setRepeats(false);
        timer.start();

        // Sleep to show splash
        try {
            Thread.sleep(2500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}