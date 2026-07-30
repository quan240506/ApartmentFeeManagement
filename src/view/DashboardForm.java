package view;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import model.User;

public class DashboardForm extends JFrame {

    private final User currentUser;

    private JLabel lblTitle;
    private JLabel lblWelcome;

    private JButton btnApartment;
    private JButton btnServiceFee;
    private JButton btnCreateCharge;
    private JButton btnPayment;
    private JButton btnStatistics;
    private JButton btnLogout;

    public DashboardForm(User currentUser) {
        this.currentUser = currentUser;

        initComponents();

        setTitle("Quản lý thu phí dịch vụ căn hộ");
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 680);

        JPanel panelMain = new JPanel();
        panelMain.setBackground(new Color(230, 240, 250));
        panelMain.setLayout(null);

        lblTitle = new JLabel(
                "<html><div style='text-align:center;'>"
                + "HỆ THỐNG QUẢN LÝ THU PHÍ<br>"
                + "DỊCH VỤ CĂN HỘ"
                + "</div></html>"
        );

        lblTitle.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        34
                )
        );
        lblTitle.setForeground(new Color(0, 51, 102));
        lblTitle.setHorizontalAlignment(
                SwingConstants.CENTER
        );
        lblTitle.setBounds(180, 30, 640, 100);

        panelMain.add(lblTitle);

        String displayName = "Người dùng";

        if (currentUser != null
                && currentUser.getFullName() != null
                && !currentUser.getFullName().isBlank()) {
            displayName = currentUser.getFullName();
        }

        lblWelcome = new JLabel(
                "Xin chào, " + displayName
        );

        lblWelcome.setFont(
                new Font(
                        "Times New Roman",
                        Font.PLAIN,
                        20
                )
        );
        lblWelcome.setForeground(new Color(60, 60, 60));
        lblWelcome.setHorizontalAlignment(
                SwingConstants.CENTER
        );
        lblWelcome.setBounds(300, 125, 400, 35);

        panelMain.add(lblWelcome);

        JPanel panelButtons = new JPanel(
                new GridLayout(3, 2, 35, 30)
        );

        panelButtons.setOpaque(false);
        panelButtons.setBounds(120, 190, 760, 330);

        btnApartment =
                createMenuButton("Quản lý căn hộ");

        btnServiceFee =
                createMenuButton("Quản lý loại phí");

        btnCreateCharge =
                createMenuButton("Lập khoản thu");

        btnPayment =
                createMenuButton("Thanh toán");

        btnStatistics =
                createMenuButton("Thống kê");

        btnLogout =
                createMenuButton("Đăng xuất");

        panelButtons.add(btnApartment);
        panelButtons.add(btnServiceFee);
        panelButtons.add(btnCreateCharge);
        panelButtons.add(btnPayment);
        panelButtons.add(btnStatistics);
        panelButtons.add(btnLogout);

        panelMain.add(panelButtons);

        btnApartment.addActionListener(
                event -> openApartmentForm()
        );

        btnServiceFee.addActionListener(
                event -> openServiceFeeForm()
        );

        btnCreateCharge.addActionListener(
                event -> openCreateChargeForm()
        );

        btnPayment.addActionListener(
                event -> openPaymentForm()
        );

        btnStatistics.addActionListener(
                event -> openStatisticsForm()
        );

        btnLogout.addActionListener(
                event -> logout()
        );

        setContentPane(panelMain);
    }

    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);

        button.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        24
                )
        );
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(0, 51, 102));
        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );
        button.setFocusPainted(false);

        return button;
    }

private void openApartmentForm() {
    ApartmentForm apartmentForm =
            new ApartmentForm();

    apartmentForm.setLocationRelativeTo(this);
    apartmentForm.setVisible(true);
}

    private void openServiceFeeForm() {
        ServiceFeeForm serviceFeeForm =
                new ServiceFeeForm();

        serviceFeeForm.setLocationRelativeTo(this);
        serviceFeeForm.setVisible(true);
    }

    private void openCreateChargeForm() {
    ChargeForm chargeForm =
            new ChargeForm();

    chargeForm.setLocationRelativeTo(this);
    chargeForm.setVisible(true);
}

    private void openPaymentForm() {

    PaymentForm paymentForm = new PaymentForm();

    paymentForm.setLocationRelativeTo(this);

    paymentForm.setVisible(true);

}

private void openStatisticsForm() {
    StatisticsForm statisticsForm =
            new StatisticsForm();

    statisticsForm.setLocationRelativeTo(this);
    statisticsForm.setVisible(true);
}
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc muốn đăng xuất không?",
                "Xác nhận đăng xuất",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            LoginForm loginForm = new LoginForm();

            loginForm.setLocationRelativeTo(null);
            loginForm.setVisible(true);

            dispose();
        }
    }
}