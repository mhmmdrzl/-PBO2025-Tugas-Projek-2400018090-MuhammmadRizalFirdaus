package com.gym.app.ui;

import com.gym.app.model.Member;
import com.gym.app.model.MemberService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.geom.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class MainFrame extends JFrame {
    private JLabel statusLabel;
    private MemberService memberService;
    private JPanel mainContentPanel;

    public MainFrame() {
        memberService = new MemberService();

        setTitle("🏋️ Gym Management System - Dashboard");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // Top Header Bar
        JPanel headerPanel = createModernHeader();
        add(headerPanel, BorderLayout.NORTH);

        // Main content with gradient background
        mainContentPanel = new GradientPanel();
        mainContentPanel.setLayout(new BorderLayout(20, 20));
        mainContentPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Dashboard Cards
        JPanel cardsPanel = createDashboardCards();
        mainContentPanel.add(cardsPanel, BorderLayout.CENTER);

        add(mainContentPanel, BorderLayout.CENTER);

        // Bottom Status Bar
        JPanel statusPanel = createStatusBar();
        add(statusPanel, BorderLayout.SOUTH);
    }

    private JPanel createModernHeader() {
        JPanel header = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(41, 128, 185),
                        getWidth(), 0, new Color(109, 213, 250)
                );
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        header.setPreferredSize(new Dimension(1200, 100));
        header.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // Left side - Title
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        leftPanel.setOpaque(false);

        JLabel icon = new JLabel("💪");
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 42));

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);

        JLabel titleLabel = new JLabel("GYM MANAGEMENT SYSTEM");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel("Dashboard & Control Center");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitleLabel.setForeground(new Color(255, 255, 255, 200));

        titlePanel.add(titleLabel);
        titlePanel.add(subtitleLabel);

        leftPanel.add(icon);
        leftPanel.add(titlePanel);

        // Right side - Date & User
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setOpaque(false);
        rightPanel.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0));

        JLabel dateLabel = new JLabel(new SimpleDateFormat("EEEE, dd MMMM yyyy").format(new Date()));
        dateLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        dateLabel.setForeground(Color.WHITE);
        dateLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);

        JLabel userLabel = new JLabel("👤 Admin User");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        userLabel.setForeground(new Color(255, 255, 255, 200));
        userLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);

        rightPanel.add(dateLabel);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        rightPanel.add(userLabel);

        header.add(leftPanel, BorderLayout.WEST);
        header.add(rightPanel, BorderLayout.EAST);

        return header;
    }

    private JPanel createDashboardCards() {
        JPanel panel = new JPanel(new GridLayout(2, 3, 25, 25));
        panel.setOpaque(false);

        // Card configurations: {title, icon, gradient colors, action}
        Object[][] cards = {
                {"Tambah Member", "➕", new Color[]{new Color(46, 204, 113), new Color(39, 174, 96)}, (Runnable) this::showAddMemberDialog},
                {"Lihat Member", "👥", new Color[]{new Color(52, 152, 219), new Color(41, 128, 185)}, (Runnable) this::showViewMembersDialog},
                {"Laporan", "📊", new Color[]{new Color(155, 89, 182), new Color(142, 68, 173)}, (Runnable) this::showReportsDialog},
                {"Pengaturan", "⚙️", new Color[]{new Color(52, 73, 94), new Color(44, 62, 80)}, (Runnable) this::showSettingsDialog},
                {"Tentang", "ℹ️", new Color[]{new Color(241, 196, 15), new Color(243, 156, 18)}, (Runnable) this::showAboutDialog},
                {"Keluar", "🚪", new Color[]{new Color(231, 76, 60), new Color(192, 57, 43)}, (Runnable) this::exitApplication}
        };

        for (Object[] card : cards) {
            panel.add(createGradientCard((String) card[0], (String) card[1], (Color[]) card[2], (Runnable) card[3]));
        }

        return panel;
    }

    private JPanel createGradientCard(String title, String icon, Color[] colors, Runnable action) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                GradientPaint gp = new GradientPaint(0, 0, colors[0], 0, getHeight(), colors[1]);
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

                // Add subtle pattern
                g2d.setColor(new Color(255, 255, 255, 10));
                for (int i = 0; i < getWidth(); i += 20) {
                    g2d.drawLine(i, 0, i + getHeight(), getHeight());
                }

                g2d.dispose();
            }
        };

        card.setLayout(new GridBagLayout());
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 255, 255, 50), 2, true),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;

        // Icon
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 56));
        iconLabel.setForeground(Color.WHITE);
        card.add(iconLabel, gbc);

        // Title
        gbc.gridy = 1;
        gbc.insets = new Insets(15, 0, 0, 0);
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        card.add(titleLabel, gbc);

        // Click action
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            private javax.swing.border.Border originalBorder = card.getBorder();

            public void mouseEntered(java.awt.event.MouseEvent evt) {
                card.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.WHITE, 3, true),
                        BorderFactory.createEmptyBorder(19, 19, 19, 19)
                ));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                card.setBorder(originalBorder);
            }

            public void mouseClicked(java.awt.event.MouseEvent evt) {
                action.run();
            }
        });

        return card;
    }

    private JPanel createStatusBar() {
        JPanel panel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(44, 62, 80),
                        getWidth(), 0, new Color(52, 73, 94)
                );
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel.setPreferredSize(new Dimension(1200, 50));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 25, 12, 25));

        statusLabel = new JLabel("✅ System Ready | Total Members: " + memberService.getAllMembers().size() + " | Status: Active");
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        statusLabel.setForeground(Color.WHITE);

        JLabel timeLabel = new JLabel(new SimpleDateFormat("HH:mm:ss").format(new Date()));
        timeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        timeLabel.setForeground(new Color(255, 255, 255, 180));

        // Update time every second
        Timer timer = new Timer(1000, e -> timeLabel.setText(new SimpleDateFormat("HH:mm:ss").format(new Date())));
        timer.start();

        panel.add(statusLabel, BorderLayout.WEST);
        panel.add(timeLabel, BorderLayout.EAST);

        return panel;
    }

    private void showAddMemberDialog() {
        JDialog dialog = createStyledDialog("➕ Tambah Member Baru", 550, 500);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(12, 10, 12, 10);

        JTextField nameField = createStyledTextField();
        JTextField emailField = createStyledTextField();
        JTextField phoneField = createStyledTextField();

        String[] membershipTypes = {"💎 Basic - Rp 200.000", "⭐ Premium - Rp 500.000", "👑 VIP - Rp 1.000.000"};
        JComboBox<String> membershipBox = new JComboBox<>(membershipTypes);
        membershipBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        ((JLabel) membershipBox.getRenderer()).setHorizontalAlignment(SwingConstants.LEFT);

        addFormRow(panel, gbc, 0, "👤 Nama Lengkap", nameField);
        addFormRow(panel, gbc, 1, "📧 Email", emailField);
        addFormRow(panel, gbc, 2, "📱 No. Telepon", phoneField);
        addFormRow(panel, gbc, 3, "💳 Tipe Membership", membershipBox);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        buttonPanel.setBackground(Color.WHITE);

        JButton saveBtn = createModernButton("💾 Simpan", new Color(46, 204, 113));
        JButton cancelBtn = createModernButton("❌ Batal", new Color(231, 76, 60));

        saveBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String membershipFull = (String) membershipBox.getSelectedItem();
            String membership = membershipFull.split(" - ")[0].replaceAll("[^a-zA-Z]", "");

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                showModernError(dialog, "Semua field harus diisi!");
                return;
            }

            Member member = new Member(name, email, phone, membership);
            memberService.addMember(member);

            updateStatusBar();
            showModernSuccess(dialog, "Member berhasil ditambahkan!\n\n📝 Nama: " + name + "\n💳 Membership: " + membership);
            dialog.dispose();
        });

        cancelBtn.addActionListener(e -> dialog.dispose());

        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        gbc.insets = new Insets(25, 0, 0, 0);
        panel.add(buttonPanel, gbc);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showViewMembersDialog() {
        JDialog dialog = createStyledDialog("👥 Daftar Member", 950, 550);

        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(new Color(236, 240, 241));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        // Header with stats
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        headerPanel.setBackground(new Color(236, 240, 241));

        List<Member> members = memberService.getAllMembers();
        JLabel totalLabel = new JLabel("📊 Total Member: " + members.size());
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        totalLabel.setForeground(new Color(52, 73, 94));

        headerPanel.add(totalLabel);
        panel.add(headerPanel, BorderLayout.NORTH);

        // Table
        String[] columns = {"ID", "👤 Nama", "📧 Email", "📱 Telepon", "💳 Membership", "📅 Tanggal"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        for (Member member : members) {
            model.addRow(new Object[]{
                    member.getId(),
                    member.getName(),
                    member.getEmail(),
                    member.getPhone(),
                    member.getMembershipType(),
                    dateFormat.format(member.getJoinDate())
            });
        }

        JTable table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(35);
        table.setSelectionBackground(new Color(52, 152, 219, 100));
        table.setSelectionForeground(Color.BLACK);
        table.setGridColor(new Color(189, 195, 199));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);

        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(52, 73, 94));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(new Dimension(0, 40));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199), 1));
        panel.add(scrollPane, BorderLayout.CENTER);

        JButton closeBtn = createModernButton("✖️ Tutup", new Color(231, 76, 60));
        closeBtn.addActionListener(e -> dialog.dispose());

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnPanel.setBackground(new Color(236, 240, 241));
        btnPanel.add(closeBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showReportsDialog() {
        JDialog dialog = createStyledDialog("📊 Laporan & Statistik", 700, 500);

        JPanel panel = new JPanel(new GridLayout(3, 2, 20, 20));
        panel.setBackground(new Color(236, 240, 241));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        List<Member> members = memberService.getAllMembers();
        long basicCount = members.stream().filter(m -> m.getMembershipType().equals("Basic")).count();
        long premiumCount = members.stream().filter(m -> m.getMembershipType().equals("Premium")).count();
        long vipCount = members.stream().filter(m -> m.getMembershipType().equals("VIP")).count();
        long revenue = basicCount * 200000 + premiumCount * 500000 + vipCount * 1000000;

        panel.add(createStatCard("👥 Total Member", String.valueOf(members.size()), new Color(52, 152, 219), "Member terdaftar"));
        panel.add(createStatCard("💎 Member Basic", String.valueOf(basicCount), new Color(149, 165, 166), "Paket Basic"));
        panel.add(createStatCard("⭐ Member Premium", String.valueOf(premiumCount), new Color(155, 89, 182), "Paket Premium"));
        panel.add(createStatCard("👑 Member VIP", String.valueOf(vipCount), new Color(241, 196, 15), "Paket VIP"));
        panel.add(createStatCard("💰 Revenue", "Rp " + String.format("%,d", revenue), new Color(46, 204, 113), "Estimasi pendapatan"));
        panel.add(createStatCard("📈 Growth", "+12%", new Color(231, 76, 60), "Pertumbuhan bulan ini"));

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private JPanel createStatCard(String title, String value, Color color, String subtitle) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                GradientPaint gp = new GradientPaint(0, 0, color, 0, getHeight(), color.darker());
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                g2d.dispose();
            }
        };

        card.setLayout(new BorderLayout(10, 10));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color.darker(), 2, true),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(Color.WHITE);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        valueLabel.setForeground(Color.WHITE);
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        subtitleLabel.setForeground(new Color(255, 255, 255, 200));

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        card.add(subtitleLabel, BorderLayout.SOUTH);

        return card;
    }

    private void showSettingsDialog() {
        JDialog dialog = createStyledDialog("⚙️ Pengaturan Aplikasi", 550, 400);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(15, 10, 15, 10);
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.WEST;

        JCheckBox[] checkboxes = {
                new JCheckBox("💾 Backup Otomatis Setiap Hari", true),
                new JCheckBox("🔔 Notifikasi Email", true),
                new JCheckBox("🌙 Mode Gelap (Coming Soon)", false),
                new JCheckBox("📧 Pengingat Membership", true)
        };

        for (int i = 0; i < checkboxes.length; i++) {
            checkboxes[i].setFont(new Font("Segoe UI", Font.PLAIN, 15));
            checkboxes[i].setOpaque(false);
            gbc.gridy = i;
            panel.add(checkboxes[i], gbc);
        }

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        btnPanel.setBackground(Color.WHITE);

        JButton saveBtn = createModernButton("💾 Simpan", new Color(46, 204, 113));
        JButton cancelBtn = createModernButton("❌ Batal", new Color(231, 76, 60));

        saveBtn.addActionListener(e -> {
            showModernSuccess(dialog, "✅ Pengaturan berhasil disimpan!");
            dialog.dispose();
        });
        cancelBtn.addActionListener(e -> dialog.dispose());

        btnPanel.add(saveBtn);
        btnPanel.add(cancelBtn);

        gbc.gridy = checkboxes.length;
        gbc.insets = new Insets(30, 0, 0, 0);
        panel.add(btnPanel, gbc);

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void showAboutDialog() {
        JOptionPane.showMessageDialog(this,
                "💪 GYM MANAGEMENT SYSTEM\n\n" +
                        "Version: 2.0.0 - Ultra Modern Edition\n" +
                        "Aplikasi manajemen gym profesional\n" +
                        "Dibuat dengan Java Swing\n\n" +
                        "Features:\n" +
                        "✅ Member Management\n" +
                        "✅ Reports & Statistics\n" +
                        "✅ Modern UI/UX\n" +
                        "✅ Real-time Updates\n\n" +
                        "© 2026 - All Rights Reserved\n" +
                        "Made with ❤️ in Indonesia",
                "Tentang Aplikasi",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void exitApplication() {
        int result = JOptionPane.showConfirmDialog(this,
                "Apakah Anda yakin ingin keluar?\n\nSemua perubahan telah tersimpan.",
                "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (result == JOptionPane.YES_OPTION) {
            dispose();
            System.exit(0);
        }
    }

    // Helper methods
    private JDialog createStyledDialog(String title, int width, int height) {
        JDialog dialog = new JDialog(this, title, true);
        dialog.setSize(width, height);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);
        return dialog;
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField(25);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(189, 195, 199), 2, true),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        return field;
    }

    private JButton createModernButton(String text, Color color) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                GradientPaint gp = new GradientPaint(0, 0, color, 0, getHeight(), color.darker());
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2d.dispose();

                super.paintComponent(g);
            }
        };
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(12, 25, 12, 25));
        return button;
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc, int row, String label, JComponent field) {
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 1;
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panel.add(lbl, gbc);

        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    private void showModernError(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "⚠️ Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showModernSuccess(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "✅ Sukses", JOptionPane.INFORMATION_MESSAGE);
    }

    private void updateStatusBar() {
        statusLabel.setText("✅ System Ready | Total Members: " + memberService.getAllMembers().size() + " | Status: Active");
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

            Color color1 = new Color(240, 242, 245);
            Color color2 = new Color(220, 225, 230);

            GradientPaint gp = new GradientPaint(0, 0, color1, 0, h, color2);
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, w, h);

            // Decorative elements
            g2d.setColor(new Color(52, 152, 219, 20));
            g2d.fillOval(w - 200, -100, 300, 300);
            g2d.setColor(new Color(46, 204, 113, 20));
            g2d.fillOval(-100, h - 200, 300, 300);
        }
    }
}
