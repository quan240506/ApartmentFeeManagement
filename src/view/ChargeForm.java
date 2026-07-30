/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import manager.ChargeManager;
import manager.ServiceFeeManager;
import model.Charge;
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
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;

import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class ChargeForm extends JFrame {

    private final ChargeManager chargeManager;
    private final ServiceFeeManager serviceFeeManager;

    private JTextField txtId;
    private JTextField txtApartmentId;
    private JTextField txtCreatedDate;
    private JTextField txtDueDate;
    private JTextField txtTotalAmount;
    private JTextField txtSearch;

    private JComboBox<ServiceFeeItem> cboServiceFee;
    private JComboBox<String> cboStatus;
    private JSpinner spnQuantity;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;
    private JButton btnSearch;
    private JButton btnShowAll;
    private JButton btnCalculate;
    private JButton btnBack;

    private JTable tblCharge;
    private DefaultTableModel tableModel;

    private JLabel lblCount;

    private final DecimalFormat moneyFormat =
            new DecimalFormat("#,##0");

    private final SimpleDateFormat dateFormat =
            new SimpleDateFormat("dd/MM/yyyy");

    public ChargeForm() {
        chargeManager = new ChargeManager();
        serviceFeeManager =
                new ServiceFeeManager();

        dateFormat.setLenient(false);

        initComponents();
        loadServiceFees();
        loadTable();
        clearForm();

        setTitle("Lập khoản thu");
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void initComponents() {
        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setSize(1230, 750);

        JPanel panelMain = new JPanel();
        panelMain.setLayout(null);
        panelMain.setBackground(
                new Color(225, 238, 250)
        );

        /*
         * Menu bên trái
         */
        JPanel panelMenu = new JPanel();
        panelMenu.setLayout(null);
        panelMenu.setBackground(
                new Color(0, 65, 125)
        );
        panelMenu.setBounds(0, 0, 190, 720);

        JLabel lblMenuTitle = new JLabel(
                "<html><div style='text-align:center;'>"
                + "LẬP<br>KHOẢN THU"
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
        lblMenuTitle.setBounds(10, 25, 170, 85);

        panelMenu.add(lblMenuTitle);

        btnAdd = createMenuButton("Thêm");
        btnAdd.setBounds(15, 140, 160, 48);
        panelMenu.add(btnAdd);

        btnUpdate = createMenuButton("Sửa");
        btnUpdate.setBounds(15, 202, 160, 48);
        panelMenu.add(btnUpdate);

        btnDelete = createMenuButton("Xóa");
        btnDelete.setBounds(15, 264, 160, 48);
        panelMenu.add(btnDelete);

        btnClear = createMenuButton("Làm mới");
        btnClear.setBounds(15, 326, 160, 48);
        panelMenu.add(btnClear);

        btnSearch = createMenuButton("Tìm kiếm");
        btnSearch.setBounds(15, 388, 160, 48);
        panelMenu.add(btnSearch);

        btnShowAll =
                createMenuButton("Hiển thị tất cả");

        btnShowAll.setBounds(15, 450, 160, 48);
        panelMenu.add(btnShowAll);

        btnBack = createMenuButton("Quay lại");
        btnBack.setBounds(15, 630, 160, 48);
        panelMenu.add(btnBack);

        panelMain.add(panelMenu);

        /*
         * Tiêu đề
         */
        JLabel lblTitle =
                new JLabel("LẬP KHOẢN THU DỊCH VỤ");

        lblTitle.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        31
                )
        );
        lblTitle.setForeground(
                new Color(0, 51, 102)
        );
        lblTitle.setHorizontalAlignment(
                SwingConstants.CENTER
        );
        lblTitle.setBounds(320, 15, 750, 50);

        panelMain.add(lblTitle);

        /*
         * Dòng 1
         */
        JLabel lblId =
                createLabel("Mã khoản thu:");

        lblId.setBounds(220, 80, 145, 35);
        panelMain.add(lblId);

        txtId = createTextField();
        txtId.setEditable(true);
        txtId.setBounds(370, 80, 180, 38);
        panelMain.add(txtId);

        JLabel lblApartment =
                createLabel("Mã căn hộ:");

        lblApartment.setBounds(650, 80, 120, 35);
        panelMain.add(lblApartment);

        txtApartmentId = createTextField();
        txtApartmentId.setBounds(
                780, 80, 300, 38
        );
        panelMain.add(txtApartmentId);

        /*
         * Dòng 2
         */
        JLabel lblServiceFee =
                createLabel("Loại phí:");

        lblServiceFee.setBounds(220, 140, 145, 35);
        panelMain.add(lblServiceFee);

        cboServiceFee = new JComboBox<>();
        cboServiceFee.setFont(
                new Font(
                        "Times New Roman",
                        Font.PLAIN,
                        18
                )
        );
        cboServiceFee.setBounds(
                370, 140, 320, 38
        );
        panelMain.add(cboServiceFee);

        JLabel lblQuantity =
                createLabel("Số lượng:");

        lblQuantity.setBounds(730, 140, 100, 35);
        panelMain.add(lblQuantity);

        spnQuantity = new JSpinner(
                new SpinnerNumberModel(
                        1.0,
                        0.1,
                        1000000.0,
                        0.1
                )
        );

        spnQuantity.setFont(
                new Font(
                        "Times New Roman",
                        Font.PLAIN,
                        18
                )
        );
        spnQuantity.setBounds(
                835, 140, 180, 38
        );
        panelMain.add(spnQuantity);

        /*
         * Dòng 3
         */
        JLabel lblCreatedDate =
                createLabel("Ngày lập:");

        lblCreatedDate.setBounds(
                220, 200, 145, 35
        );
        panelMain.add(lblCreatedDate);

        txtCreatedDate = createTextField();
        txtCreatedDate.setBounds(
                370, 200, 200, 38
        );
        panelMain.add(txtCreatedDate);

        JLabel lblDueDate =
                createLabel("Hạn thanh toán:");

        lblDueDate.setBounds(
                650, 200, 145, 35
        );
        panelMain.add(lblDueDate);

        txtDueDate = createTextField();
        txtDueDate.setBounds(
                800, 200, 200, 38
        );
        panelMain.add(txtDueDate);

        /*
         * Dòng 4
         */
        JLabel lblTotal =
                createLabel("Tổng tiền:");

        lblTotal.setBounds(
                220, 260, 145, 35
        );
        panelMain.add(lblTotal);

        txtTotalAmount = createTextField();
        txtTotalAmount.setEditable(false);
        txtTotalAmount.setHorizontalAlignment(
                JTextField.RIGHT
        );
        txtTotalAmount.setBounds(
                370, 260, 220, 38
        );
        panelMain.add(txtTotalAmount);

        btnCalculate =
                new JButton("Tính tiền");

        btnCalculate.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        17
                )
        );
        btnCalculate.setForeground(Color.WHITE);
        btnCalculate.setBackground(
                new Color(0, 102, 180)
        );
        btnCalculate.setFocusPainted(false);
        btnCalculate.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );
        btnCalculate.setBounds(
                600, 260, 120, 38
        );

        panelMain.add(btnCalculate);

        JLabel lblStatus =
                createLabel("Trạng thái:");

        lblStatus.setBounds(
                760, 260, 115, 35
        );
        panelMain.add(lblStatus);

        cboStatus = new JComboBox<>(
                new String[]{
                    "Chưa thanh toán",
                    "Đã thanh toán",
                    "Quá hạn"
                }
        );

        cboStatus.setFont(
                new Font(
                        "Times New Roman",
                        Font.PLAIN,
                        18
                )
        );
        cboStatus.setBounds(
                880, 260, 200, 38
        );
        panelMain.add(cboStatus);

        /*
         * Tìm kiếm
         */
        JLabel lblSearch =
                createLabel("Tìm theo mã căn hộ:");

        lblSearch.setBounds(
                220, 320, 175, 35
        );
        panelMain.add(lblSearch);

        txtSearch = createTextField();
        txtSearch.setBounds(
                400, 320, 430, 38
        );
        panelMain.add(txtSearch);

        JButton btnQuickSearch =
                new JButton("Tìm");

        btnQuickSearch.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        18
                )
        );
        btnQuickSearch.setForeground(Color.WHITE);
        btnQuickSearch.setBackground(
                new Color(0, 102, 180)
        );
        btnQuickSearch.setFocusPainted(false);
        btnQuickSearch.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );
        btnQuickSearch.setBounds(
                845, 320, 110, 38
        );

        panelMain.add(btnQuickSearch);

        /*
         * Bảng khoản thu
         */
        String[] columns = {
            "Mã",
            "Mã căn hộ",
            "Mã loại phí",
            "Tên loại phí",
            "Số lượng",
            "Tổng tiền",
            "Ngày lập",
            "Hạn đóng",
            "Trạng thái"
        };

        tableModel =
                new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(
                    int row,
                    int column
            ) {
                return false;
            }
        };

        tblCharge = new JTable(tableModel);
        tblCharge.setFont(
                new Font(
                        "Times New Roman",
                        Font.PLAIN,
                        16
                )
        );
        tblCharge.setRowHeight(31);
        tblCharge.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );
        tblCharge.setDefaultRenderer(
                Object.class,
                new ChargeTableRenderer()
        );

        JTableHeader header =
                tblCharge.getTableHeader();

        header.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        16
                )
        );
        header.setForeground(Color.WHITE);
        header.setBackground(
                new Color(0, 65, 125)
        );
        header.setReorderingAllowed(false);

        JScrollPane scrollPane =
                new JScrollPane(tblCharge);

        scrollPane.setBounds(
                210, 385, 980, 270
        );

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(0, 65, 125)
                )
        );

        panelMain.add(scrollPane);

        lblCount =
                new JLabel("Tổng số khoản thu: 0");

        lblCount.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        18
                )
        );
        lblCount.setForeground(
                new Color(0, 51, 102)
        );
        lblCount.setBounds(
                210, 665, 300, 30
        );

        panelMain.add(lblCount);

        /*
         * Sự kiện
         */
        btnCalculate.addActionListener(
                event -> calculateTotal()
        );

        spnQuantity.addChangeListener(
                event -> calculateTotal()
        );

        cboServiceFee.addActionListener(
                event -> calculateTotal()
        );

        btnAdd.addActionListener(
                event -> addCharge()
        );

        btnUpdate.addActionListener(
                event -> updateCharge()
        );

        btnDelete.addActionListener(
                event -> deleteCharge()
        );

        btnClear.addActionListener(
                event -> clearForm()
        );

        btnSearch.addActionListener(
                event -> searchCharge()
        );

        btnQuickSearch.addActionListener(
                event -> searchCharge()
        );

        btnShowAll.addActionListener(event -> {
            txtSearch.setText("");
            loadTable();
        });

        btnBack.addActionListener(
                event -> dispose()
        );

        tblCharge.getSelectionModel()
                .addListSelectionListener(event -> {

            if (!event.getValueIsAdjusting()) {
                fillFormFromSelectedRow();
            }
        });

        setContentPane(panelMain);
    }

    private JButton createMenuButton(
            String text
    ) {
        JButton button = new JButton(text);

        button.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        19
                )
        );
        button.setForeground(Color.WHITE);
        button.setBackground(
                new Color(0, 51, 102)
        );
        button.setFocusPainted(false);
        button.setBorder(null);
        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);

        label.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        18
                )
        );

        return label;
    }

    private JTextField createTextField() {
        JTextField textField =
                new JTextField();

        textField.setFont(
                new Font(
                        "Times New Roman",
                        Font.PLAIN,
                        18
                )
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

    private void loadServiceFees() {
        cboServiceFee.removeAllItems();
     
        for (ServiceFee fee
                : serviceFeeManager.getAll()) {

            cboServiceFee.addItem(
                    new ServiceFeeItem(
                            fee.getId(),
                            fee.getFeeName(),
                            fee.getUnitPrice()
                    )
            );
        }
    }

    private void loadTable() {
        displayList(chargeManager.getAll());
    }

    private void displayList(
            List<Charge> list
    ) {
        tableModel.setRowCount(0);

        for (Charge charge : list) {
            tableModel.addRow(new Object[]{
                charge.getId(),
                charge.getApartmentId(),
                charge.getServiceFeeId(),
                findServiceFeeName(
                        charge.getServiceFeeId()
                ),
                charge.getQuantity(),
                moneyFormat.format(
                        charge.getTotalAmount()
                ),
                charge.getCreatedDate() == null
                        ? ""
                        : dateFormat.format(
                                charge.getCreatedDate()
                        ),
                charge.getDueDate() == null
                        ? ""
                        : dateFormat.format(
                                charge.getDueDate()
                        ),
                charge.getStatus()
            });
        }

        lblCount.setText(
                "Tổng số khoản thu: "
                + list.size()
        );
    }

    private String findServiceFeeName(
            int serviceFeeId
    ) {
        for (ServiceFee fee
                : serviceFeeManager.getAll()) {

            if (fee.getId() == serviceFeeId) {
                return fee.getFeeName();
            }
        }

        return "";
    }

private void calculateTotal() {
    ServiceFeeItem selectedItem =
            (ServiceFeeItem) cboServiceFee.getSelectedItem();

    if (selectedItem == null) {
        txtTotalAmount.setText("0");
        return;
    }

    double quantity =
            ((Number) spnQuantity.getValue()).doubleValue();

    double unitPrice = selectedItem.getUnitPrice();

    double totalAmount = quantity * unitPrice;

    txtTotalAmount.setText(moneyFormat.format(totalAmount));
}

    private Charge getChargeFromForm() {
        String apartmentIdText =
                txtApartmentId.getText().trim();

        if (apartmentIdText.isEmpty()) {
            showMessage(
                    "Vui lòng nhập mã căn hộ.",
                    JOptionPane.WARNING_MESSAGE
            );

            txtApartmentId.requestFocus();
            return null;
        }

        int apartmentId;

        try {
            apartmentId =
                    Integer.parseInt(
                            apartmentIdText
                    );
        } catch (NumberFormatException exception) {
            showMessage(
                    "Mã căn hộ phải là số nguyên.",
                    JOptionPane.WARNING_MESSAGE
            );

            txtApartmentId.requestFocus();
            return null;
        }

        ServiceFeeItem selectedFee =
                (ServiceFeeItem)
                        cboServiceFee
                                .getSelectedItem();

        if (selectedFee == null) {
            showMessage(
                    "Chưa có loại phí.",
                    JOptionPane.WARNING_MESSAGE
            );

            return null;
        }

double quantity =
        ((Number) spnQuantity.getValue()).doubleValue();
        String createdDateText =
                txtCreatedDate.getText().trim();

        String dueDateText =
                txtDueDate.getText().trim();

        Date createdDate;
        Date dueDate;

        try {
            createdDate =
                    dateFormat.parse(
                            createdDateText
                    );

            dueDate =
                    dateFormat.parse(
                            dueDateText
                    );
        } catch (ParseException exception) {
            showMessage(
                    "Ngày phải đúng định dạng dd/MM/yyyy.",
                    JOptionPane.WARNING_MESSAGE
            );

            return null;
        }

        if (dueDate.before(createdDate)) {
            showMessage(
                    "Hạn thanh toán không được trước ngày lập.",
                    JOptionPane.WARNING_MESSAGE
            );

            txtDueDate.requestFocus();
            return null;
        }

        double totalAmount =
                selectedFee.getUnitPrice()
                * quantity;

        Charge charge = new Charge();

        charge.setApartmentId(apartmentId);
        charge.setServiceFeeId(
                selectedFee.getId()
        );
        charge.setQuantity(quantity);
        charge.setTotalAmount(totalAmount);
        charge.setCreatedDate(createdDate);
        charge.setDueDate(dueDate);
        charge.setStatus(
                cboStatus.getSelectedItem()
                        .toString()
        );

        return charge;
    }

    private void addCharge() {
        Charge charge =
                getChargeFromForm();

        if (charge == null) {
            return;
        }

        if (chargeManager.insert(charge)) {
            showMessage(
                    "Lập khoản thu thành công.",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadTable();
            clearForm();
        } else {
            showMessage(
                    "Không thể lập khoản thu.",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void updateCharge() {
        if (txtId.getText().trim().isEmpty()) {
            showMessage(
                    "Vui lòng chọn khoản thu cần sửa.",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        Charge charge =
                getChargeFromForm();

        if (charge == null) {
            return;
        }

        charge.setId(
                Integer.parseInt(
                        txtId.getText().trim()
                )
        );

        if (chargeManager.update(charge)) {
            showMessage(
                    "Cập nhật khoản thu thành công.",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadTable();
            clearForm();
        } else {
            showMessage(
                    "Không thể cập nhật khoản thu.",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void deleteCharge() {
        if (txtId.getText().trim().isEmpty()) {
            showMessage(
                    "Vui lòng chọn khoản thu cần xóa.",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int confirm =
                JOptionPane.showConfirmDialog(
                        this,
                        "Bạn có chắc muốn xóa khoản thu này không?",
                        "Xác nhận xóa",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        int id = Integer.parseInt(
                txtId.getText().trim()
        );

        if (chargeManager.delete(id)) {
            showMessage(
                    "Xóa khoản thu thành công.",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadTable();
            clearForm();
        } else {
            showMessage(
                    "Không thể xóa khoản thu.",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void searchCharge() {
        String keyword =
                txtSearch.getText().trim();

        if (keyword.isEmpty()) {
            showMessage(
                    "Vui lòng nhập mã căn hộ.",
                    JOptionPane.WARNING_MESSAGE
            );

            txtSearch.requestFocus();
            return;
        }

        List<Charge> result =
                new ArrayList<>();

        for (Charge charge
                : chargeManager.getAll()) {

            String apartmentId =
                    String.valueOf(
                            charge.getApartmentId()
                    );

            if (apartmentId
                    .toLowerCase(Locale.ROOT)
                    .contains(
                            keyword.toLowerCase(
                                    Locale.ROOT
                            )
                    )) {

                result.add(charge);
            }
        }

        displayList(result);

        if (result.isEmpty()) {
            showMessage(
                    "Không tìm thấy khoản thu phù hợp.",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void fillFormFromSelectedRow() {
        int row = tblCharge.getSelectedRow();

        if (row < 0) {
            return;
        }

        txtId.setText(
                tableModel.getValueAt(
                        row, 0
                ).toString()
        );

        txtApartmentId.setText(
                tableModel.getValueAt(
                        row, 1
                ).toString()
        );

        int serviceFeeId =
                Integer.parseInt(
                        tableModel.getValueAt(
                                row, 2
                        ).toString()
                );

        selectServiceFee(serviceFeeId);

        Object quantityValue =
        tableModel.getValueAt(row, 4);

int quantity = 1;

if (quantityValue instanceof Number number) {
    quantity = number.intValue();
} else if (quantityValue != null) {
    try {
        quantity = Integer.parseInt(
                quantityValue.toString()
        );
    } catch (NumberFormatException exception) {
        quantity = 1;
    }
}

spnQuantity.setValue(quantity);

        txtTotalAmount.setText(
                tableModel.getValueAt(
                        row, 5
                ).toString()
        );

        txtCreatedDate.setText(
                tableModel.getValueAt(
                        row, 6
                ).toString()
        );

        txtDueDate.setText(
                tableModel.getValueAt(
                        row, 7
                ).toString()
        );

        cboStatus.setSelectedItem(
                tableModel.getValueAt(
                        row, 8
                ).toString()
        );

        btnAdd.setEnabled(false);
        btnUpdate.setEnabled(true);
        btnDelete.setEnabled(true);
    }

    private void selectServiceFee(
            int serviceFeeId
    ) {
        for (int i = 0;
                i < cboServiceFee.getItemCount();
                i++) {

            ServiceFeeItem item =
                    cboServiceFee.getItemAt(i);

            if (item.getId() == serviceFeeId) {
                cboServiceFee
                        .setSelectedIndex(i);

                return;
            }
        }
    }

    private void clearForm() {
        txtId.setText("");
        txtApartmentId.setText("");
        txtSearch.setText("");
        txtTotalAmount.setText("");

        Date today = new Date();

        txtCreatedDate.setText(
                dateFormat.format(today)
        );

        Date dueDate = new Date(
                today.getTime()
                + 15L * 24 * 60 * 60 * 1000
        );

        txtDueDate.setText(
                dateFormat.format(dueDate)
        );

        spnQuantity.setValue(1);

        if (cboServiceFee.getItemCount() > 0) {
            cboServiceFee.setSelectedIndex(0);
        }

        cboStatus.setSelectedItem(
                "Chưa thanh toán"
        );

        tblCharge.clearSelection();

        btnAdd.setEnabled(true);
        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);

        calculateTotal();

        txtApartmentId.requestFocus();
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

    private static class ServiceFeeItem {

        private final int id;
        private final String name;
        private final double unitPrice;

        public ServiceFeeItem(
                int id,
                String name,
                double unitPrice
        ) {
            this.id = id;
            this.name = name;
            this.unitPrice = unitPrice;
        }

        public int getId() {
            return id;
        }

        public double getUnitPrice() {
            return unitPrice;
        }

        @Override
        public String toString() {
            return id
                    + " - "
                    + name
                    + " - "
                    + new DecimalFormat("#,##0")
                            .format(unitPrice)
                    + "đ";
        }
    }

    private static class ChargeTableRenderer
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
