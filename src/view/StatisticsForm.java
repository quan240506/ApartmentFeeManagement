package view;

import manager.ChargeManager;
import manager.PaymentManager;
import model.Charge;
import model.Payment;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Font;

import java.text.DecimalFormat;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;

import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class StatisticsForm extends JFrame {

    private final ChargeManager chargeManager;
    private final PaymentManager paymentManager;

    private JLabel lblTotalCharges;
    private JLabel lblTotalChargeAmount;
    private JLabel lblTotalPayments;
    private JLabel lblTotalPaidAmount;
    private JLabel lblRemainingAmount;

    private JLabel lblUnpaidCount;
    private JLabel lblPaidCount;
    private JLabel lblOverdueCount;

    private JTextField txtSearch;

    private JButton btnSearch;
    private JButton btnShowAll;
    private JButton btnRefresh;
    private JButton btnBack;

    private JTable tblStatistics;
    private DefaultTableModel tableModel;

    private final DecimalFormat moneyFormat =
            new DecimalFormat("#,##0");

    public StatisticsForm() {
        chargeManager = new ChargeManager();
        paymentManager = new PaymentManager();

        initComponents();
        loadStatistics();

        setTitle("Thống kê thu phí dịch vụ căn hộ");
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1240, 750);

        JPanel panelMain = new JPanel();
        panelMain.setLayout(null);
        panelMain.setBackground(new Color(225, 238, 250));

        /*
         * Menu bên trái
         */
        JPanel panelMenu = new JPanel();
        panelMenu.setLayout(null);
        panelMenu.setBackground(new Color(0, 65, 125));
        panelMenu.setBounds(0, 0, 190, 720);

        JLabel lblMenuTitle = new JLabel(
                "<html><div style='text-align:center;'>"
                + "THỐNG KÊ<br>THU PHÍ"
                + "</div></html>"
        );

        lblMenuTitle.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        25
                )
        );
        lblMenuTitle.setForeground(Color.WHITE);
        lblMenuTitle.setHorizontalAlignment(
                SwingConstants.CENTER
        );
        lblMenuTitle.setBounds(10, 30, 170, 80);

        panelMenu.add(lblMenuTitle);

        btnRefresh = createMenuButton("Làm mới");
        btnRefresh.setBounds(15, 160, 160, 48);
        panelMenu.add(btnRefresh);

        btnShowAll = createMenuButton("Hiển thị tất cả");
        btnShowAll.setBounds(15, 230, 160, 48);
        panelMenu.add(btnShowAll);

        btnBack = createMenuButton("Quay lại");
        btnBack.setBounds(15, 620, 160, 48);
        panelMenu.add(btnBack);

        panelMain.add(panelMenu);

        /*
         * Tiêu đề
         */
        JLabel lblTitle = new JLabel(
                "THỐNG KÊ THU PHÍ DỊCH VỤ CĂN HỘ"
        );

        lblTitle.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        31
                )
        );
        lblTitle.setForeground(new Color(0, 51, 102));
        lblTitle.setHorizontalAlignment(
                SwingConstants.CENTER
        );
        lblTitle.setBounds(290, 15, 800, 50);

        panelMain.add(lblTitle);

        /*
         * Các ô thống kê tổng quan
         */
        JPanel panelSummary = new JPanel();
        panelSummary.setLayout(null);
        panelSummary.setBackground(new Color(240, 247, 255));
        panelSummary.setBorder(
                BorderFactory.createLineBorder(
                        new Color(0, 65, 125)
                )
        );
        panelSummary.setBounds(215, 75, 980, 210);

        lblTotalCharges = createStatisticLabel(
                "Tổng số khoản thu: 0"
        );
        lblTotalCharges.setBounds(25, 20, 285, 45);
        panelSummary.add(lblTotalCharges);

        lblTotalChargeAmount = createStatisticLabel(
                "Tổng tiền phải thu: 0đ"
        );
        lblTotalChargeAmount.setBounds(335, 20, 300, 45);
        panelSummary.add(lblTotalChargeAmount);

        lblRemainingAmount = createStatisticLabel(
                "Còn phải thu: 0đ"
        );
        lblRemainingAmount.setBounds(650, 20, 300, 45);
        panelSummary.add(lblRemainingAmount);

        lblTotalPayments = createStatisticLabel(
                "Tổng số thanh toán: 0"
        );
        lblTotalPayments.setBounds(25, 80, 285, 45);
        panelSummary.add(lblTotalPayments);

        lblTotalPaidAmount = createStatisticLabel(
                "Tổng tiền đã thu: 0đ"
        );
        lblTotalPaidAmount.setBounds(335, 80, 300, 45);
        panelSummary.add(lblTotalPaidAmount);

        lblUnpaidCount = createSmallStatisticLabel(
                "Chưa thanh toán: 0"
        );
        lblUnpaidCount.setBounds(25, 145, 280, 40);
        panelSummary.add(lblUnpaidCount);

        lblPaidCount = createSmallStatisticLabel(
                "Đã thanh toán: 0"
        );
        lblPaidCount.setBounds(335, 145, 280, 40);
        panelSummary.add(lblPaidCount);

        lblOverdueCount = createSmallStatisticLabel(
                "Quá hạn: 0"
        );
        lblOverdueCount.setBounds(650, 145, 280, 40);
        panelSummary.add(lblOverdueCount);

        panelMain.add(panelSummary);

        /*
         * Tìm kiếm
         */
        JLabel lblSearch = new JLabel(
                "Tìm theo mã căn hộ:"
        );

        lblSearch.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        18
                )
        );
        lblSearch.setBounds(215, 305, 170, 38);
        panelMain.add(lblSearch);

        txtSearch = new JTextField();
        txtSearch.setFont(
                new Font(
                        "Times New Roman",
                        Font.PLAIN,
                        18
                )
        );
        txtSearch.setBorder(
                BorderFactory.createMatteBorder(
                        0,
                        0,
                        2,
                        0,
                        new Color(0, 65, 125)
                )
        );
        txtSearch.setOpaque(false);
        txtSearch.setBounds(390, 305, 420, 38);

        panelMain.add(txtSearch);

        btnSearch = new JButton("Tìm kiếm");
        btnSearch.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        18
                )
        );
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setBackground(new Color(0, 102, 180));
        btnSearch.setFocusPainted(false);
        btnSearch.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );
        btnSearch.setBounds(830, 305, 140, 38);

        panelMain.add(btnSearch);

        /*
         * Bảng thống kê theo căn hộ
         */
        String[] columns = {
            "Mã căn hộ",
            "Số khoản thu",
            "Tổng phải thu",
            "Số thanh toán",
            "Tổng đã thu",
            "Còn phải thu"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(
                    int row,
                    int column
            ) {
                return false;
            }
        };

        tblStatistics = new JTable(tableModel);
        tblStatistics.setFont(
                new Font(
                        "Times New Roman",
                        Font.PLAIN,
                        17
                )
        );
        tblStatistics.setRowHeight(32);
        tblStatistics.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );
        tblStatistics.setDefaultRenderer(
                Object.class,
                new StatisticsTableRenderer()
        );

        JTableHeader header =
                tblStatistics.getTableHeader();

        header.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        17
                )
        );
        header.setForeground(Color.WHITE);
        header.setBackground(new Color(0, 65, 125));
        header.setReorderingAllowed(false);

        JScrollPane scrollPane =
                new JScrollPane(tblStatistics);

        scrollPane.setBounds(215, 365, 980, 300);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(0, 65, 125)
                )
        );

        panelMain.add(scrollPane);

        /*
         * Sự kiện
         */
        btnRefresh.addActionListener(
                event -> loadStatistics()
        );

        btnShowAll.addActionListener(event -> {
            txtSearch.setText("");
            loadStatistics();
        });

        btnSearch.addActionListener(
                event -> searchByApartment()
        );

        txtSearch.addActionListener(
                event -> searchByApartment()
        );

        btnBack.addActionListener(
                event -> dispose()
        );

        setContentPane(panelMain);
    }

    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);

        button.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        19
                )
        );
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(0, 51, 102));
        button.setFocusPainted(false);
        button.setBorder(null);
        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    private JLabel createStatisticLabel(String text) {
        JLabel label = new JLabel(text);

        label.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        20
                )
        );
        label.setForeground(new Color(0, 51, 102));
        label.setHorizontalAlignment(
                SwingConstants.CENTER
        );
        label.setOpaque(true);
        label.setBackground(Color.WHITE);
        label.setBorder(
                BorderFactory.createLineBorder(
                        new Color(0, 102, 180)
                )
        );

        return label;
    }

    private JLabel createSmallStatisticLabel(
            String text
    ) {
        JLabel label = new JLabel(text);

        label.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        18
                )
        );
        label.setForeground(new Color(0, 51, 102));
        label.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        return label;
    }

    private void loadStatistics() {
        List<Charge> charges =
                chargeManager.getAll();

        List<Payment> payments =
                paymentManager.getAll();

        updateSummary(charges, payments);
        displayApartmentStatistics(
                buildApartmentStatistics(
                        charges,
                        payments
                )
        );
    }

    private void updateSummary(
            List<Charge> charges,
            List<Payment> payments
    ) {
        double totalChargeAmount = 0;
        double totalPaidAmount = 0;

        int unpaidCount = 0;
        int paidCount = 0;
        int overdueCount = 0;

        for (Charge charge : charges) {
            totalChargeAmount +=
                    charge.getTotalAmount();

            String status = charge.getStatus();

            if (status == null) {
                continue;
            }

            if ("Chưa thanh toán"
                    .equalsIgnoreCase(status)) {
                unpaidCount++;
            } else if ("Đã thanh toán"
                    .equalsIgnoreCase(status)) {
                paidCount++;
            } else if ("Quá hạn"
                    .equalsIgnoreCase(status)) {
                overdueCount++;
            }
        }

        for (Payment payment : payments) {
            Charge charge = chargeManager.findById(payment.getChargeId());

        if (charge != null) {
            totalPaidAmount += charge.getTotalAmount();
        }
                }

        double remainingAmount =
                totalChargeAmount - totalPaidAmount;

        if (remainingAmount < 0) {
            remainingAmount = 0;
        }

        lblTotalCharges.setText(
                "Tổng số khoản thu: "
                + charges.size()
        );

        lblTotalChargeAmount.setText(
                "Tổng tiền phải thu: "
                + moneyFormat.format(
                        totalChargeAmount
                )
                + "đ"
        );

        lblTotalPayments.setText(
                "Tổng số thanh toán: "
                + payments.size()
        );

        lblTotalPaidAmount.setText(
                "Tổng tiền đã thu: "
                + moneyFormat.format(
                        totalPaidAmount
                )
                + "đ"
        );

        lblRemainingAmount.setText(
                "Còn phải thu: "
                + moneyFormat.format(
                        remainingAmount
                )
                + "đ"
        );

        lblUnpaidCount.setText(
                "Chưa thanh toán: "
                + unpaidCount
        );

        lblPaidCount.setText(
                "Đã thanh toán: "
                + paidCount
        );

        lblOverdueCount.setText(
                "Quá hạn: "
                + overdueCount
        );
    }

    private List<ApartmentStatistic>
            buildApartmentStatistics(
                    List<Charge> charges,
                    List<Payment> payments
            ) {

        Map<Integer, ApartmentStatistic> map =
                new LinkedHashMap<>();

        for (Charge charge : charges) {
            int apartmentId =
                    charge.getApartmentId();

            ApartmentStatistic statistic =
                    map.computeIfAbsent(
                            apartmentId,
                            id -> new ApartmentStatistic(id)
                    );

            statistic.chargeCount++;
            statistic.totalChargeAmount +=
                    charge.getTotalAmount();
        }

        for (Payment payment : payments) {
            Charge charge = chargeManager.findById(payment.getChargeId());

        if (charge == null) {
            continue;
        }

int apartmentId = charge.getApartmentId();
            ApartmentStatistic statistic =
                    map.computeIfAbsent(
                            apartmentId,
                            id -> new ApartmentStatistic(id)
                    );

            statistic.paymentCount++;
            statistic.totalPaidAmount += charge.getTotalAmount();
        }

        return new ArrayList<>(map.values());
    }

    private void displayApartmentStatistics(
            List<ApartmentStatistic> list
    ) {
        tableModel.setRowCount(0);

        for (ApartmentStatistic statistic : list) {
            double remaining =
                    statistic.totalChargeAmount
                    - statistic.totalPaidAmount;

            if (remaining < 0) {
                remaining = 0;
            }

            tableModel.addRow(new Object[]{
                statistic.apartmentId,
                statistic.chargeCount,
                moneyFormat.format(
                        statistic.totalChargeAmount
                ),
                statistic.paymentCount,
                moneyFormat.format(
                        statistic.totalPaidAmount
                ),
                moneyFormat.format(remaining)
            });
        }
    }

    private void searchByApartment() {
        String keyword =
                txtSearch.getText().trim();

        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng nhập mã căn hộ cần tìm.",
                    "Thông báo",
                    JOptionPane.WARNING_MESSAGE
            );

            txtSearch.requestFocus();
            return;
        }

        List<ApartmentStatistic> allStatistics =
                buildApartmentStatistics(
                        chargeManager.getAll(),
                        paymentManager.getAll()
                );

        List<ApartmentStatistic> result =
                new ArrayList<>();

        for (ApartmentStatistic statistic
                : allStatistics) {

            String apartmentId =
                    String.valueOf(
                            statistic.apartmentId
                    );

            if (apartmentId.contains(keyword)) {
                result.add(statistic);
            }
        }

        displayApartmentStatistics(result);

        if (result.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Không tìm thấy căn hộ phù hợp.",
                    "Thông báo",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private static class ApartmentStatistic {

        private final int apartmentId;

        private int chargeCount;
        private int paymentCount;

        private double totalChargeAmount;
        private double totalPaidAmount;

        public ApartmentStatistic(
                int apartmentId
        ) {
            this.apartmentId = apartmentId;
        }
    }

    private static class StatisticsTableRenderer
            extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(
                JTable table,
                Object value,
                boolean isSelected,
                boolean hasFocus,
                int row,
                int column
        ) {
            Component component =
                    super.getTableCellRendererComponent(
                            table,
                            value,
                            isSelected,
                            hasFocus,
                            row,
                            column
                    );

            if (isSelected) {
                component.setBackground(
                        new Color(190, 225, 255)
                );
                component.setForeground(Color.BLACK);
            } else if (row % 2 == 0) {
                component.setBackground(
                        new Color(240, 247, 255)
                );
                component.setForeground(Color.BLACK);
            } else {
                component.setBackground(Color.WHITE);
                component.setForeground(Color.BLACK);
            }

            setHorizontalAlignment(
                    SwingConstants.CENTER
            );

            return component;
        }
    }
}