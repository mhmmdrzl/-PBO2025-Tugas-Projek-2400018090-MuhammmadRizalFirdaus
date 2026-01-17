package com.gym.app.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public LoginFrame() {
        setTitle("🏋️ Gym Management System - Login");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        initUI();
    }

    private void initUI() {
        // Custom panel with gradient background
        JPanel mainPanel = new GradientPanel();
        mainPanel.setLayout(new GridBagLayout());

        // Login card panel
        JPanel loginCard = new JPanel();
        loginCard.setLayout(new BoxLayout(loginCard, BoxLayout.Y_AXIS));
        loginCard.setBackground(new Color(255, 255, 255, 245));
        loginCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(189, 195, 199, 100), 1),
                BorderFactory.createEmptyBorder(50, 60, 50, 60)
        ));

        // Add shadow effect
        loginCard.setBorder(BorderFactory.createCompoundBorder(
                new ShadowBorder(),
                BorderFactory.createEmptyBorder(50, 60, 50, 60)
        ));

        // Logo/Icon
        JLabel iconLabel = new JLabel("💪", SwingConstants.CENTER);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 72));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        iconLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        // Title
        JLabel titleLabel = new JLabel("GYM MANAGEMENT", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(new Color(44, 62, 80));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Subtitle
        JLabel subtitleLabel = new JLabel("Your Fitness, Our Priority", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        subtitleLabel.setForeground(new Color(127, 140, 141));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitleLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 35, 0));

        // Username Panel
        JPanel userPanel = createInputPanel("👤", "Username");
        usernameField = new JTextField(25);
        styleTextField(usernameField);
        userPanel.add(usernameField);

        // Password Panel
        JPanel passPanel = createInputPanel("🔒", "Password");
        passwordField = new JPasswordField(25);
        styleTextField(passwordField);
        passPanel.add(passwordField);

        // Login Button
        loginButton = new JButton("🚀 LOGIN NOW") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(52, 152, 219),
                        0, getHeight(), new Color(41, 128, 185)
                );
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                g2.dispose();

                super.paintComponent(g);
            }
        };
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setContentAreaFilled(false);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setMaximumSize(new Dimension(350, 55));
        loginButton.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));

        // Info label
        JLabel infoLabel = new JLabel("<html><center><small>Default credentials: <b>admin</b> / <b>admin</b></small></center></html>");
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        infoLabel.setForeground(new Color(149, 165, 166));
        infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        infoLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        // Add components to card
        loginCard.add(iconLabel);
        loginCard.add(titleLabel);
        loginCard.add(subtitleLabel);
        loginCard.add(Box.createRigidArea(new Dimension(0, 10)));
        loginCard.add(userPanel);
        loginCard.add(Box.createRigidArea(new Dimension(0, 20)));
        loginCard.add(passPanel);
        loginCard.add(Box.createRigidArea(new Dimension(0, 35)));
        loginCard.add(loginButton);
        loginCard.add(infoLabel);

        // Actions
        loginButton.addActionListener(e -> performLogin());
        passwordField.addActionListener(e -> performLogin());

        // Hover effect
        loginButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                loginButton.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createEmptyBorder(15, 30, 15, 30),
                        BorderFactory.createLineBorder(new Color(255, 255, 255, 50), 2)
                ));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                loginButton.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));
            }
        });

        mainPanel.add(loginCard);
        add(mainPanel);
    }

    private JPanel createInputPanel(String icon, String label) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel labelComp = new JLabel(icon + " " + label);
        labelComp.setFont(new Font("Segoe UI", Font.BOLD, 14));
        labelComp.setForeground(new Color(52, 73, 94));
        labelComp.setAlignmentX(Component.LEFT_ALIGNMENT);
        labelComp.setBorder(BorderFactory.createEmptyBorder(0, 5, 8, 0));

        panel.add(labelComp);
        return panel;
    }

    private void styleTextField(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(189, 195, 199), 2, true),
                BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));
        field.setMaximumSize(new Dimension(350, 50));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Focus effect
        field.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                field.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(52, 152, 219), 2, true),
                        BorderFactory.createEmptyBorder(12, 15, 12, 15)
                ));
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                field.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(189, 195, 199), 2, true),
                        BorderFactory.createEmptyBorder(12, 15, 12, 15)
                ));
            }
        });
    }

    private void performLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            showError("⚠️ Username dan password tidak boleh kosong!");
            return;
        }

        if (username.equals("admin") && password.equals("admin")) {
            loginButton.setEnabled(false);
            loginButton.setText("⏳ Loading...");

            Timer timer = new Timer(1000, e -> {
                dispose();
                MainFrame mainFrame = new MainFrame();
                mainFrame.setVisible(true);
            });
            timer.setRepeats(false);
            timer.start();
        } else {
            showError("❌ Username atau password salah!\n\nCoba: admin / admin");
            passwordField.setText("");
            passwordField.requestFocus();
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Login Gagal", JOptionPane.ERROR_MESSAGE);
    }

    // Gradient background panel
    class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

            int w = getWidth();
            int h = getHeight();

            // Multi-color gradient
            Color color1 = new Color(106, 17, 203);
            Color color2 = new Color(37, 117, 252);

            GradientPaint gp = new GradientPaint(0, 0, color1, w, h, color2);
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, w, h);

            // Add decorative circles
            g2d.setColor(new Color(255, 255, 255, 30));
            g2d.fillOval(-50, -50, 200, 200);
            g2d.fillOval(w - 150, h - 150, 200, 200);
            g2d.setColor(new Color(255, 255, 255, 20));
            g2d.fillOval(w - 100, 50, 150, 150);
            g2d.fillOval(100, h - 100, 120, 120);
        }
    }

    // Custom shadow border
    class ShadowBorder implements javax.swing.border.Border {
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Shadow
            g2d.setColor(new Color(0, 0, 0, 50));
            for (int i = 0; i < 10; i++) {
                g2d.drawRoundRect(x + i, y + i, width - i * 2, height - i * 2, 15, 15);
            }
            g2d.dispose();
        }

        public Insets getBorderInsets(Component c) {
            return new Insets(10, 10, 10, 10);
        }

        public boolean isBorderOpaque() {
            return false;
        }
    }
}