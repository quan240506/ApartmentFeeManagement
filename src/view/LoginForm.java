package view;

import manager.UserManager;
import model.User;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.Border;

public class LoginForm extends JFrame {

    private final UserManager userManager;

    private JLabel lblTitle;
    private JLabel lblLoginTitle;
    private JLabel lblUsername;
    private JLabel lblPassword;

    private JTextField userNameField;
    private JPasswordField passwordField;

    private JButton btnLogin;
    private JButton btnExit;

    public LoginForm() {
        userManager = new UserManager();

        initComponents();

        setTitle("Quản lý thu phí dịch vụ căn hộ");
        setLocationRelativeTo(null);
        setResizable(false);

        getRootPane().setDefaultButton(btnLogin);
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 670);

        JPanel panelBackground = new JPanel();
        panelBackground.setBackground(new Color(15, 32, 65));
        panelBackground.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 20, 10, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        lblTitle = new JLabel(
                "<html><div style='text-align:center;'>"
                + "HỆ THỐNG QUẢN LÝ THU PHÍ<br>"
                + "DỊCH VỤ CĂN HỘ"
                + "</div></html>"
        );

        lblTitle.setFont(
                new Font("Times New Roman", Font.BOLD, 36)
        );
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 20, 40, 20);

        panelBackground.add(lblTitle, gbc);

        JPanel panelLogin = new JPanel(new GridBagLayout());
        panelLogin.setBackground(new Color(30, 54, 95));

        panelLogin.setBorder(
                BorderFactory.createCompoundBorder(
                        new RoundedBorder(25),
                        BorderFactory.createEmptyBorder(
                                25,
                                40,
                                25,
                                40
                        )
                )
        );

        GridBagConstraints loginGbc =
                new GridBagConstraints();

        loginGbc.insets =
                new Insets(10, 10, 10, 10);

        loginGbc.fill =
                GridBagConstraints.HORIZONTAL;

        lblLoginTitle = new JLabel("ĐĂNG NHẬP");

        lblLoginTitle.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        30
                )
        );

        lblLoginTitle.setForeground(Color.WHITE);
        lblLoginTitle.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        loginGbc.gridx = 0;
        loginGbc.gridy = 0;
        loginGbc.gridwidth = 2;

        panelLogin.add(lblLoginTitle, loginGbc);

        lblUsername = new JLabel("Tên đăng nhập:");

        lblUsername.setFont(
                new Font(
                        "Times New Roman",
                        Font.PLAIN,
                        21
                )
        );

        lblUsername.setForeground(Color.WHITE);

        loginGbc.gridx = 0;
        loginGbc.gridy = 1;
        loginGbc.gridwidth = 1;

        panelLogin.add(lblUsername, loginGbc);

        userNameField = new JTextField(20);

        userNameField.setFont(
                new Font(
                        "Times New Roman",
                        Font.PLAIN,
                        20
                )
        );

        userNameField.setMargin(
                new Insets(8, 10, 8, 10)
        );

        loginGbc.gridx = 1;
        loginGbc.gridy = 1;

        panelLogin.add(userNameField, loginGbc);

        lblPassword = new JLabel("Mật khẩu:");

        lblPassword.setFont(
                new Font(
                        "Times New Roman",
                        Font.PLAIN,
                        21
                )
        );

        lblPassword.setForeground(Color.WHITE);

        loginGbc.gridx = 0;
        loginGbc.gridy = 2;

        panelLogin.add(lblPassword, loginGbc);

        passwordField = new JPasswordField(20);

        passwordField.setFont(
                new Font(
                        "Times New Roman",
                        Font.PLAIN,
                        20
                )
        );

        passwordField.setMargin(
                new Insets(8, 10, 8, 10)
        );

        loginGbc.gridx = 1;
        loginGbc.gridy = 2;

        panelLogin.add(passwordField, loginGbc);

        btnLogin = new JButton("Đăng nhập");

        btnLogin.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        20
                )
        );

        btnLogin.setForeground(Color.WHITE);
        btnLogin.setBackground(
                new Color(0, 102, 204)
        );

        btnLogin.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        btnLogin.setFocusPainted(false);
        btnLogin.setBorder(new RoundedBorder(15));

        btnLogin.addActionListener(
                event -> login()
        );

        loginGbc.gridx = 0;
        loginGbc.gridy = 3;
        loginGbc.gridwidth = 1;
        loginGbc.insets =
                new Insets(25, 10, 10, 10);

        panelLogin.add(btnLogin, loginGbc);

        btnExit = new JButton("Thoát");

        btnExit.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        20
                )
        );

        btnExit.setForeground(Color.WHITE);
        btnExit.setBackground(
                new Color(180, 40, 40)
        );

        btnExit.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        btnExit.setFocusPainted(false);
        btnExit.setBorder(new RoundedBorder(15));

        btnExit.addActionListener(
                event -> exitApplication()
        );

        loginGbc.gridx = 1;
        loginGbc.gridy = 3;

        panelLogin.add(btnExit, loginGbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.insets =
                new Insets(0, 150, 50, 150);

        panelBackground.add(panelLogin, gbc);

        setContentPane(panelBackground);
    }

    private void login() {
        String username =
                userNameField.getText().trim();

        String password =
                String.valueOf(
                        passwordField.getPassword()
                );

        if (username.isEmpty()) {
            showMessage(
                    "Vui lòng nhập tên đăng nhập."
            );

            userNameField.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            showMessage(
                    "Vui lòng nhập mật khẩu."
            );

            passwordField.requestFocus();
            return;
        }

        User user =
                userManager.login(
                        username,
                        password
                );

        if (user != null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Đăng nhập thành công!",
                    "Thông báo",
                    JOptionPane.INFORMATION_MESSAGE
            );

            openDashboard(user);
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Tên đăng nhập hoặc mật khẩu không đúng.",
                    "Đăng nhập thất bại",
                    JOptionPane.ERROR_MESSAGE
            );

            passwordField.setText("");
            passwordField.requestFocus();
        }
    }

    private void openDashboard(User user) {
        DashboardForm dashboardForm =
                new DashboardForm(user);

        dashboardForm.setLocationRelativeTo(null);
        dashboardForm.setVisible(true);

        dispose();
    }

    private void exitApplication() {
        int confirm =
                JOptionPane.showConfirmDialog(
                        this,
                        "Bạn có chắc muốn thoát chương trình không?",
                        "Xác nhận thoát",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(
                this,
                message,
                "Thông báo",
                JOptionPane.WARNING_MESSAGE
        );
    }

    public User getUser() {
        String username =
                userNameField.getText().trim();

        String password =
                String.valueOf(
                        passwordField.getPassword()
                );

        return userManager.login(
                username,
                password
        );
    }

    public static class RoundedBorder
            implements Border {

        private final int radius;

        public RoundedBorder(int radius) {
            this.radius = radius;
        }

        @Override
        public Insets getBorderInsets(
                Component component
        ) {
            return new Insets(
                    radius + 1,
                    radius + 1,
                    radius + 2,
                    radius
            );
        }

        @Override
        public boolean isBorderOpaque() {
            return false;
        }

        @Override
        public void paintBorder(
                Component component,
                Graphics graphics,
                int x,
                int y,
                int width,
                int height
        ) {
            graphics.setColor(Color.WHITE);

            graphics.drawRoundRect(
                    x,
                    y,
                    width - 1,
                    height - 1,
                    radius,
                    radius
            );
        }
    }
}