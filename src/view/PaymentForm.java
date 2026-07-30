package view;

import manager.ApartmentManager;
import manager.ChargeManager;
import manager.PaymentManager;
import manager.ServiceFeeManager;

import model.Apartment;
import model.Charge;
import model.Payment;
import model.ServiceFee;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Font;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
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

public class PaymentForm extends JFrame {

    /*
     * Manager
     */
    private final PaymentManager paymentManager;
    private final ChargeManager chargeManager;
    private final ApartmentManager apartmentManager;
    private final ServiceFeeManager serviceFeeManager;

    /*
     * Thành phần nhập liệu
     */
    private JTextField txtId;
    private JComboBox<ChargeItem> cboCharge;

    private JTextField txtApartment;
    private JTextField txtServiceFee;
    private JTextField txtQuantity;
    private JTextField txtTotalAmount;
    private JTextField txtPaymentDate;
    private JTextField txtSearch;

    /*
     * Nút chức năng
     */
    private JButton btnPay;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;
    private JButton btnSearch;
    private JButton btnShowAll;
    private JButton btnBack;

    /*
     * Bảng
     */
    private JTable tblPayment;
    private DefaultTableModel tableModel;
    private JLabel lblCount;

    /*
     * Định dạng
     */
    private final DecimalFormat moneyFormat =
            new DecimalFormat("#,##0.##");

    private final DecimalFormat quantityFormat =
            new DecimalFormat("#,##0.##");

    private final SimpleDateFormat dateFormat =
            new SimpleDateFormat("dd/MM/yyyy");

    public PaymentForm() {
        paymentManager = new PaymentManager();
        chargeManager = new ChargeManager();
        apartmentManager = new ApartmentManager();
        serviceFeeManager = new ServiceFeeManager();

        dateFormat.setLenient(false);

        initComponents();
        loadUnpaidCharges();
        loadTable();
        clearForm();

        setTitle("Quản lý thanh toán");
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1250, 750);

        JPanel panelMain = new JPanel();
        panelMain.setLayout(null);
        panelMain.setBackground(new Color(225, 238, 250));

        /*
         * Menu trái
         */
        JPanel panelMenu = new JPanel();
        panelMenu.setLayout(null);
        panelMenu.setBackground(new Color(0, 65, 125));
        panelMenu.setBounds(0, 0, 190, 720);

        JLabel lblMenuTitle = new JLabel(
                "<html><div style='text-align:center;'>"
                + "QUẢN LÝ<br>THANH TOÁN"
                + "</div></html>"
        );

        lblMenuTitle.setFont(
                new Font("Times New Roman", Font.BOLD, 23)
        );
        lblMenuTitle.setForeground(Color.WHITE);
        lblMenuTitle.setHorizontalAlignment(
                SwingConstants.CENTER
        );
        lblMenuTitle.setBounds(10, 20, 170, 90);

        panelMenu.add(lblMenuTitle);

        btnPay = createMenuButton("Thanh toán");
        btnPay.setBounds(15, 135, 160, 48);
        panelMenu.add(btnPay);

        btnUpdate = createMenuButton("Sửa ngày");
        btnUpdate.setBounds(15, 197, 160, 48);
        panelMenu.add(btnUpdate);

        btnDelete = createMenuButton("Xóa");
        btnDelete.setBounds(15, 259, 160, 48);
        panelMenu.add(btnDelete);

        btnClear = createMenuButton("Làm mới");
        btnClear.setBounds(15, 321, 160, 48);
        panelMenu.add(btnClear);

        btnSearch = createMenuButton("Tìm kiếm");
        btnSearch.setBounds(15, 383, 160, 48);
        panelMenu.add(btnSearch);

        btnShowAll = createMenuButton("Hiển thị tất cả");
        btnShowAll.setBounds(15, 445, 160, 48);
        panelMenu.add(btnShowAll);

        btnBack = createMenuButton("Quay lại");
        btnBack.setBounds(15, 645, 160, 48);
        panelMenu.add(btnBack);

        panelMain.add(panelMenu);

        /*
         * Tiêu đề
         */
        JLabel lblTitle =
                new JLabel("QUẢN LÝ THANH TOÁN DỊCH VỤ");

        lblTitle.setFont(
                new Font("Times New Roman", Font.BOLD, 31)
        );
        lblTitle.setForeground(new Color(0, 51, 102));
        lblTitle.setHorizontalAlignment(
                SwingConstants.CENTER
        );
        lblTitle.setBounds(300, 12, 820, 50);

        panelMain.add(lblTitle);

        /*
         * Dòng 1: mã thanh toán và khoản thu
         */
        JLabel lblId = createLabel("Mã thanh toán:");
        lblId.setBounds(220, 75, 145, 35);
        panelMain.add(lblId);

        txtId = createTextField();
        txtId.setEditable(false);
        txtId.setBounds(365, 75, 180, 38);
        panelMain.add(txtId);

        JLabel lblCharge = createLabel("Khoản thu:");
        lblCharge.setBounds(590, 75, 110, 35);
        panelMain.add(lblCharge);

        cboCharge = new JComboBox<>();
        cboCharge.setFont(
                new Font("Times New Roman", Font.PLAIN, 17)
        );
        cboCharge.setBounds(700, 75, 475, 38);
        panelMain.add(cboCharge);

        /*
         * Dòng 2: căn hộ và loại phí
         */
        JLabel lblApartment = createLabel("Căn hộ:");
        lblApartment.setBounds(220, 130, 145, 35);
        panelMain.add(lblApartment);

        txtApartment = createTextField();
        txtApartment.setEditable(false);
        txtApartment.setBounds(365, 130, 260, 38);
        panelMain.add(txtApartment);

        JLabel lblServiceFee = createLabel("Loại phí:");
        lblServiceFee.setBounds(680, 130, 110, 35);
        panelMain.add(lblServiceFee);

        txtServiceFee = createTextField();
        txtServiceFee.setEditable(false);
        txtServiceFee.setBounds(790, 130, 385, 38);
        panelMain.add(txtServiceFee);

        /*
         * Dòng 3: số lượng và tổng tiền
         */
        JLabel lblQuantity = createLabel("Số lượng:");
        lblQuantity.setBounds(220, 185, 145, 35);
        panelMain.add(lblQuantity);

        txtQuantity = createTextField();
        txtQuantity.setEditable(false);
        txtQuantity.setBounds(365, 185, 260, 38);
        panelMain.add(txtQuantity);

        JLabel lblTotalAmount = createLabel("Tổng tiền:");
        lblTotalAmount.setBounds(680, 185, 110, 35);
        panelMain.add(lblTotalAmount);

        txtTotalAmount = createTextField();
        txtTotalAmount.setEditable(false);
        txtTotalAmount.setHorizontalAlignment(
                JTextField.RIGHT
        );
        txtTotalAmount.setBounds(790, 185, 385, 38);
        panelMain.add(txtTotalAmount);

        /*
         * Dòng 4: ngày thanh toán
         */
        JLabel lblPaymentDate =
                createLabel("Ngày thanh toán:");

        lblPaymentDate.setBounds(220, 240, 145, 35);
        panelMain.add(lblPaymentDate);

        txtPaymentDate = createTextField();
        txtPaymentDate.setBounds(365, 240, 260, 38);
        txtPaymentDate.setToolTipText("dd/MM/yyyy");
        panelMain.add(txtPaymentDate);

        JLabel lblDateFormat =
                new JLabel("(dd/MM/yyyy)");

        lblDateFormat.setFont(
                new Font("Times New Roman", Font.ITALIC, 15)
        );
        lblDateFormat.setBounds(635, 240, 110, 35);
        panelMain.add(lblDateFormat);

        /*
         * Tìm kiếm
         */
        JLabel lblSearch =
                createLabel("Tìm căn hộ/khoản thu:");

        lblSearch.setBounds(220, 295, 185, 35);
        panelMain.add(lblSearch);

        txtSearch = createTextField();
        txtSearch.setBounds(405, 295, 530, 38);
        panelMain.add(txtSearch);

        JButton btnQuickSearch = new JButton("Tìm");

        btnQuickSearch.setFont(
                new Font("Times New Roman", Font.BOLD, 18)
        );
        btnQuickSearch.setForeground(Color.WHITE);
        btnQuickSearch.setBackground(
                new Color(0, 102, 180)
        );
        btnQuickSearch.setFocusPainted(false);
        btnQuickSearch.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );
        btnQuickSearch.setBounds(955, 295, 110, 38);

        panelMain.add(btnQuickSearch);

        /*
         * Bảng thanh toán
         */
        String[] columns = {
            "Mã TT",
            "Mã khoản thu",
            "Căn hộ",
            "Loại phí",
            "Số lượng",
            "Tổng tiền",
            "Ngày thanh toán"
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

        tblPayment = new JTable(tableModel);

        tblPayment.setFont(
                new Font("Times New Roman", Font.PLAIN, 17)
        );

        tblPayment.setRowHeight(32);

        tblPayment.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        tblPayment.setDefaultRenderer(
                Object.class,
                new PaymentTableRenderer()
        );

        JTableHeader header =
                tblPayment.getTableHeader();

        header.setFont(
                new Font("Times New Roman", Font.BOLD, 16)
        );
        header.setForeground(Color.WHITE);
        header.setBackground(new Color(0, 65, 125));
        header.setReorderingAllowed(false);

        tblPayment.getColumnModel()
                .getColumn(0).setPreferredWidth(65);

        tblPayment.getColumnModel()
                .getColumn(1).setPreferredWidth(100);

        tblPayment.getColumnModel()
                .getColumn(2).setPreferredWidth(130);

        tblPayment.getColumnModel()
                .getColumn(3).setPreferredWidth(180);

        tblPayment.getColumnModel()
                .getColumn(4).setPreferredWidth(100);

        tblPayment.getColumnModel()
                .getColumn(5).setPreferredWidth(140);

        tblPayment.getColumnModel()
                .getColumn(6).setPreferredWidth(140);

        JScrollPane scrollPane =
                new JScrollPane(tblPayment);

        scrollPane.setBounds(215, 350, 990, 285);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(0, 65, 125)
                )
        );

        panelMain.add(scrollPane);

        lblCount = new JLabel("Tổng số thanh toán: 0");

        lblCount.setFont(
                new Font("Times New Roman", Font.BOLD, 18)
        );

        lblCount.setForeground(new Color(0, 51, 102));
        lblCount.setBounds(215, 645, 350, 30);

        panelMain.add(lblCount);

        /*
         * Sự kiện
         */
        cboCharge.addActionListener(
                event -> fillChargeInformation()
        );

        btnPay.addActionListener(
                event -> addPayment()
        );

        btnUpdate.addActionListener(
                event -> updatePayment()
        );

        btnDelete.addActionListener(
                event -> deletePayment()
        );

        btnClear.addActionListener(
                event -> clearForm()
        );

        btnSearch.addActionListener(
                event -> searchPayment()
        );

        btnQuickSearch.addActionListener(
                event -> searchPayment()
        );

        btnShowAll.addActionListener(event -> {
            txtSearch.setText("");
            loadTable();
        });

        btnBack.addActionListener(
                event -> dispose()
        );

        tblPayment.getSelectionModel()
                .addListSelectionListener(event -> {

            if (!event.getValueIsAdjusting()) {
                fillFormFromSelectedRow();
            }
        });

        setContentPane(panelMain);
    }

    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);

        button.setFont(
                new Font("Times New Roman", Font.BOLD, 19)
        );

        button.setForeground(Color.WHITE);
        button.setBackground(new Color(0, 51, 102));
        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        button.setFocusPainted(false);
        button.setBorder(null);

        return button;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);

        label.setFont(
                new Font("Times New Roman", Font.BOLD, 18)
        );

        return label;
    }

    private JTextField createTextField() {
        JTextField textField = new JTextField();

        textField.setFont(
                new Font("Times New Roman", Font.PLAIN, 18)
        );

        textField.setBorder(
                BorderFactory.createMatteBorder(
                        0,
                        0,
                        2,
                        0,
                        new Color(0, 65, 125)
                )
        );

        textField.setOpaque(false);

        return textField;
    }

    /*
     * Nạp các khoản chưa thanh toán
     */
    private void loadUnpaidCharges() {
        cboCharge.removeAllItems();

        List<Charge> unpaidCharges =
                chargeManager.getUnpaidCharges();

        for (Charge charge : unpaidCharges) {
            cboCharge.addItem(
                    new ChargeItem(charge)
            );
        }

        if (cboCharge.getItemCount() > 0) {
            cboCharge.setSelectedIndex(0);
            fillChargeInformation();
        } else {
            clearChargeInformation();
        }
    }

    /*
     * Hiện dữ liệu khoản thu đang chọn
     */
    private void fillChargeInformation() {
        ChargeItem selectedItem =
                (ChargeItem) cboCharge.getSelectedItem();

        if (selectedItem == null) {
            clearChargeInformation();
            return;
        }

        Charge charge = selectedItem.getCharge();

        txtApartment.setText(
                findApartmentDisplay(
                        charge.getApartmentId()
                )
        );

        txtServiceFee.setText(
                findServiceFeeName(
                        charge.getServiceFeeId()
                )
        );

        txtQuantity.setText(
                quantityFormat.format(
                        charge.getQuantity()
                )
        );

        txtTotalAmount.setText(
                moneyFormat.format(
                        charge.getTotalAmount()
                ) + " đ"
        );
    }

    private void clearChargeInformation() {
        txtApartment.setText("");
        txtServiceFee.setText("");
        txtQuantity.setText("");
        txtTotalAmount.setText("");
    }

    /*
     * Nạp bảng
     */
    private void loadTable() {
        displayList(paymentManager.getAll());
    }

    private void displayList(List<Payment> payments) {
        tableModel.setRowCount(0);

        for (Payment payment : payments) {
            Charge charge =
                    chargeManager.findById(
                            payment.getChargeId()
                    );

            if (charge == null) {
                tableModel.addRow(new Object[]{
                    payment.getId(),
                    payment.getChargeId(),
                    "",
                    "",
                    "",
                    "",
                    formatDate(payment.getPaymentDate())
                });

                continue;
            }

            tableModel.addRow(new Object[]{
                payment.getId(),
                payment.getChargeId(),
                findApartmentDisplay(
                        charge.getApartmentId()
                ),
                findServiceFeeName(
                        charge.getServiceFeeId()
                ),
                quantityFormat.format(
                        charge.getQuantity()
                ),
                moneyFormat.format(
                        charge.getTotalAmount()
                ) + " đ",
                formatDate(payment.getPaymentDate())
            });
        }

        lblCount.setText(
                "Tổng số thanh toán: " + payments.size()
        );
    }

    private String formatDate(Date date) {
        if (date == null) {
            return "";
        }

        return dateFormat.format(date);
    }

    /*
     * Lấy Payment từ form
     */
    private Payment getPaymentFromForm() {
        ChargeItem selectedItem =
                (ChargeItem) cboCharge.getSelectedItem();

        if (selectedItem == null) {
            showMessage(
                    "Hiện không có khoản thu chưa thanh toán.",
                    JOptionPane.WARNING_MESSAGE
            );
            return null;
        }

        String paymentDateText =
                txtPaymentDate.getText().trim();

        if (paymentDateText.isEmpty()) {
            showMessage(
                    "Vui lòng nhập ngày thanh toán.",
                    JOptionPane.WARNING_MESSAGE
            );
            txtPaymentDate.requestFocus();
            return null;
        }

        Date paymentDate;

        try {
            paymentDate =
                    dateFormat.parse(paymentDateText);
        } catch (ParseException exception) {
            showMessage(
                    "Ngày thanh toán phải đúng định dạng dd/MM/yyyy.",
                    JOptionPane.WARNING_MESSAGE
            );
            txtPaymentDate.requestFocus();
            return null;
        }

        if (paymentDate.after(new Date())) {
            showMessage(
                    "Ngày thanh toán không được lớn hơn hôm nay.",
                    JOptionPane.WARNING_MESSAGE
            );
            txtPaymentDate.requestFocus();
            return null;
        }

        Payment payment = new Payment();

        payment.setChargeId(
                selectedItem.getCharge().getId()
        );

        payment.setPaymentDate(paymentDate);

        return payment;
    }

    /*
     * Thanh toán khoản thu
     */
    private void addPayment() {
        Payment payment = getPaymentFromForm();

        if (payment == null) {
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Xác nhận thanh toán khoản thu KT"
                + payment.getChargeId()
                + "?",
                "Xác nhận thanh toán",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        boolean paymentInserted =
                paymentManager.insert(payment);

        if (!paymentInserted) {
            showMessage(
                    "Không thể thanh toán. Khoản thu có thể đã được thanh toán.",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        boolean chargeUpdated =
                chargeManager.markAsPaid(
                        payment.getChargeId()
                );

        if (!chargeUpdated) {
            /*
             * Hoàn tác Payment nếu cập nhật Charge thất bại
             */
            paymentManager.delete(payment.getId());

            showMessage(
                    "Không thể cập nhật trạng thái khoản thu.",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        showMessage(
                "Thanh toán thành công.",
                JOptionPane.INFORMATION_MESSAGE
        );

        loadTable();
        loadUnpaidCharges();
        clearForm();
    }

    /*
     * Chỉ cập nhật ngày thanh toán
     */
    private void updatePayment() {
        int selectedRow = tblPayment.getSelectedRow();

        if (selectedRow < 0
                || txtId.getText().trim().isEmpty()) {

            showMessage(
                    "Vui lòng chọn thanh toán cần sửa.",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int paymentId;

        try {
            paymentId =
                    Integer.parseInt(
                            txtId.getText().trim()
                    );
        } catch (NumberFormatException exception) {
            showMessage(
                    "Mã thanh toán không hợp lệ.",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        Payment oldPayment =
                paymentManager.findById(paymentId);

        if (oldPayment == null) {
            showMessage(
                    "Không tìm thấy thanh toán.",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        String paymentDateText =
                txtPaymentDate.getText().trim();

        Date paymentDate;

        try {
            paymentDate =
                    dateFormat.parse(paymentDateText);
        } catch (ParseException exception) {
            showMessage(
                    "Ngày thanh toán phải đúng định dạng dd/MM/yyyy.",
                    JOptionPane.WARNING_MESSAGE
            );
            txtPaymentDate.requestFocus();
            return;
        }

        if (paymentDate.after(new Date())) {
            showMessage(
                    "Ngày thanh toán không được lớn hơn hôm nay.",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        Payment updatedPayment = new Payment();

        updatedPayment.setId(oldPayment.getId());
        updatedPayment.setChargeId(
                oldPayment.getChargeId()
        );
        updatedPayment.setPaymentDate(paymentDate);

        if (paymentManager.update(updatedPayment)) {
            showMessage(
                    "Cập nhật ngày thanh toán thành công.",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadTable();
            clearForm();
        } else {
            showMessage(
                    "Không thể cập nhật thanh toán.",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /*
     * Xóa Payment và đưa Charge về chưa thanh toán
     */
    private void deletePayment() {
        int selectedRow = tblPayment.getSelectedRow();

        if (selectedRow < 0) {
            showMessage(
                    "Vui lòng chọn thanh toán cần xóa.",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int paymentId =
                Integer.parseInt(
                        tableModel.getValueAt(
                                selectedRow,
                                0
                        ).toString()
                );

        Payment payment =
                paymentManager.findById(paymentId);

        if (payment == null) {
            showMessage(
                    "Không tìm thấy thanh toán.",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc muốn xóa thanh toán này không?\n"
                + "Khoản thu sẽ chuyển về trạng thái Chưa thanh toán.",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        int chargeId = payment.getChargeId();

        if (!paymentManager.delete(paymentId)) {
            showMessage(
                    "Không thể xóa thanh toán.",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        Charge charge =
                chargeManager.findById(chargeId);

        if (charge != null) {
            charge.setStatus("Chưa thanh toán");
            chargeManager.update(charge);
        }

        showMessage(
                "Xóa thanh toán thành công.",
                JOptionPane.INFORMATION_MESSAGE
        );

        loadTable();
        loadUnpaidCharges();
        clearForm();
    }

    /*
     * Tìm theo mã khoản thu, mã căn hộ hoặc mã căn hộ hiển thị
     */
    private void searchPayment() {
        String keyword =
                txtSearch.getText()
                        .trim()
                        .toLowerCase(Locale.ROOT);

        if (keyword.isEmpty()) {
            showMessage(
                    "Vui lòng nhập thông tin cần tìm.",
                    JOptionPane.WARNING_MESSAGE
            );
            txtSearch.requestFocus();
            return;
        }

        List<Payment> result = new ArrayList<>();

        for (Payment payment : paymentManager.getAll()) {
            Charge charge =
                    chargeManager.findById(
                            payment.getChargeId()
                    );

            String paymentId =
                    String.valueOf(payment.getId());

            String chargeId =
                    String.valueOf(
                            payment.getChargeId()
                    );

            String apartmentText = "";

            if (charge != null) {
                apartmentText =
                        findApartmentDisplay(
                                charge.getApartmentId()
                        ).toLowerCase(Locale.ROOT);
            }

            if (paymentId.contains(keyword)
                    || chargeId.contains(keyword)
                    || apartmentText.contains(keyword)) {

                result.add(payment);
            }
        }

        displayList(result);

        if (result.isEmpty()) {
            showMessage(
                    "Không tìm thấy thanh toán phù hợp.",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    /*
     * Khi chọn một dòng trong bảng
     */
    private void fillFormFromSelectedRow() {
        int row = tblPayment.getSelectedRow();

        if (row < 0) {
            return;
        }

        int paymentId =
                Integer.parseInt(
                        tableModel.getValueAt(
                                row,
                                0
                        ).toString()
                );

        Payment payment =
                paymentManager.findById(paymentId);

        if (payment == null) {
            return;
        }

        Charge charge =
                chargeManager.findById(
                        payment.getChargeId()
                );

        txtId.setText(
                String.valueOf(payment.getId())
        );

        txtPaymentDate.setText(
                formatDate(payment.getPaymentDate())
        );

        cboCharge.setEnabled(false);

        if (charge != null) {
            txtApartment.setText(
                    findApartmentDisplay(
                            charge.getApartmentId()
                    )
            );

            txtServiceFee.setText(
                    findServiceFeeName(
                            charge.getServiceFeeId()
                    )
            );

            txtQuantity.setText(
                    quantityFormat.format(
                            charge.getQuantity()
                    )
            );

            txtTotalAmount.setText(
                    moneyFormat.format(
                            charge.getTotalAmount()
                    ) + " đ"
            );
        } else {
            clearChargeInformation();
        }

        btnPay.setEnabled(false);
        btnUpdate.setEnabled(true);
        btnDelete.setEnabled(true);
    }

    /*
     * Làm mới form
     */
    private void clearForm() {
        txtId.setText("");
        txtSearch.setText("");

        txtPaymentDate.setText(
                dateFormat.format(new Date())
        );

        tblPayment.clearSelection();

        cboCharge.setEnabled(true);

        btnPay.setEnabled(
                cboCharge.getItemCount() > 0
        );

        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);

        if (cboCharge.getItemCount() > 0) {
            cboCharge.setSelectedIndex(0);
            fillChargeInformation();
        } else {
            clearChargeInformation();
        }
    }

    /*
     * Tìm căn hộ
     */
    private String findApartmentDisplay(int apartmentId) {
        for (Apartment apartment
                : apartmentManager.getAll()) {

            if (apartment.getId() == apartmentId) {
                String apartmentCode =
                        apartment.getApartmentCode();

                if (apartmentCode == null
                        || apartmentCode.trim().isEmpty()) {

                    return String.valueOf(apartmentId);
                }

                return apartmentCode;
            }
        }

        return String.valueOf(apartmentId);
    }

    /*
     * Tìm tên loại phí
     */
    private String findServiceFeeName(int serviceFeeId) {
        for (ServiceFee fee
                : serviceFeeManager.getAll()) {

            if (fee.getId() == serviceFeeId) {
                return fee.getFeeName();
            }
        }

        return String.valueOf(serviceFeeId);
    }

    private void showMessage(
            String message,
            int messageType
    ) {
        JOptionPane.showMessageDialog(
                this,
                message,
                "Thông báo",
                messageType
        );
    }

    /*
     * Item hiển thị trong ComboBox khoản thu
     */
    private class ChargeItem {

        private final Charge charge;

        public ChargeItem(Charge charge) {
            this.charge = charge;
        }

        public Charge getCharge() {
            return charge;
        }

        @Override
        public String toString() {
            return "KT" + charge.getId()
                    + " - "
                    + findApartmentDisplay(
                            charge.getApartmentId()
                    )
                    + " - "
                    + findServiceFeeName(
                            charge.getServiceFeeId()
                    )
                    + " - "
                    + moneyFormat.format(
                            charge.getTotalAmount()
                    )
                    + " đ";
        }
    }

    /*
     * Màu bảng
     */
    private static class PaymentTableRenderer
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

            return component;
        }
    }
}