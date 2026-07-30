/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import manager.ServiceFeeManager;
import model.ServiceFee;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Insets;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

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
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

public class ServiceFeeForm extends JFrame {

    private final ServiceFeeManager serviceFeeManager;

    private JTextField txtId;
    private JTextField txtFeeName;
    private JTextField txtUnit;
    private JTextField txtUnitPrice;
    private JTextField txtSearch;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;
    private JButton btnSearch;
    private JButton btnShowAll;
    private JButton btnBack;

    private JTable tblServiceFee;
    private DefaultTableModel tableModel;

    private final DecimalFormat moneyFormat =
            new DecimalFormat("#,##0");

    public ServiceFeeForm() {
        serviceFeeManager = new ServiceFeeManager();

        initComponents();
        loadTable();

        setTitle("Quản lý loại phí");
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1150, 680);

        JPanel panelMain = new JPanel();
        panelMain.setLayout(null);
        panelMain.setBackground(new Color(225, 238, 250));

        /*
         * Thanh chức năng bên trái
         */
        JPanel panelMenu = new JPanel();
        panelMenu.setLayout(null);
        panelMenu.setBackground(new Color(0, 65, 125));
        panelMenu.setBounds(0, 0, 190, 650);

        JLabel lblMenuTitle = new JLabel(
                "<html><div style='text-align:center;'>"
                + "QUẢN LÝ<br>LOẠI PHÍ"
                + "</div></html>"
        );

        lblMenuTitle.setFont(
                new Font("Times New Roman", Font.BOLD, 24)
        );
        lblMenuTitle.setForeground(Color.WHITE);
        lblMenuTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblMenuTitle.setBounds(10, 30, 170, 80);

        panelMenu.add(lblMenuTitle);

        btnAdd = createMenuButton("Thêm");
        btnAdd.setBounds(15, 150, 160, 48);
        panelMenu.add(btnAdd);

        btnUpdate = createMenuButton("Sửa");
        btnUpdate.setBounds(15, 215, 160, 48);
        panelMenu.add(btnUpdate);

        btnDelete = createMenuButton("Xóa");
        btnDelete.setBounds(15, 280, 160, 48);
        panelMenu.add(btnDelete);

        btnClear = createMenuButton("Làm mới");
        btnClear.setBounds(15, 345, 160, 48);
        panelMenu.add(btnClear);

        btnSearch = createMenuButton("Tìm kiếm");
        btnSearch.setBounds(15, 410, 160, 48);
        panelMenu.add(btnSearch);

        btnShowAll = createMenuButton("Hiển thị tất cả");
        btnShowAll.setBounds(15, 475, 160, 48);
        panelMenu.add(btnShowAll);

        btnBack = createMenuButton("Quay lại");
        btnBack.setBounds(15, 570, 160, 48);
        panelMenu.add(btnBack);

        panelMain.add(panelMenu);

        /*
         * Tiêu đề
         */
        JLabel lblTitle = new JLabel("QUẢN LÝ LOẠI PHÍ DỊCH VỤ");

        lblTitle.setFont(
                new Font("Times New Roman", Font.BOLD, 31)
        );
        lblTitle.setForeground(new Color(0, 51, 102));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setBounds(300, 20, 700, 50);

        panelMain.add(lblTitle);

        /*
         * Mã phí
         */
        JLabel lblId = createLabel("Mã loại phí:");
        lblId.setBounds(230, 100, 130, 35);
        panelMain.add(lblId);

        txtId = createTextField();
        txtId.setBounds(365, 100, 180, 38);
        txtId.setEditable(true);
        panelMain.add(txtId);

        /*
         * Tên phí
         */
        JLabel lblFeeName = createLabel("Tên loại phí:");
        lblFeeName.setBounds(610, 100, 140, 35);
        panelMain.add(lblFeeName);

        txtFeeName = createTextField();
        txtFeeName.setBounds(750, 100, 310, 38);
        panelMain.add(txtFeeName);

        /*
         * Đơn vị tính
         */
        JLabel lblUnit = createLabel("Đơn vị tính:");
        lblUnit.setBounds(230, 165, 130, 35);
        panelMain.add(lblUnit);

        txtUnit = createTextField();
        txtUnit.setBounds(365, 165, 180, 38);
        panelMain.add(txtUnit);

        /*
         * Đơn giá
         */
        JLabel lblUnitPrice = createLabel("Đơn giá:");
        lblUnitPrice.setBounds(610, 165, 140, 35);
        panelMain.add(lblUnitPrice);

        txtUnitPrice = createTextField();
        txtUnitPrice.setBounds(750, 165, 310, 38);
        panelMain.add(txtUnitPrice);

        /*
         * Tìm kiếm
         */
        JLabel lblSearch = createLabel("Tìm theo tên:");
        lblSearch.setBounds(230, 235, 130, 35);
        panelMain.add(lblSearch);

        txtSearch = createTextField();
        txtSearch.setBounds(365, 235, 450, 38);
        panelMain.add(txtSearch);

        JButton btnQuickSearch = new JButton("Tìm");
        btnQuickSearch.setFont(
                new Font("Times New Roman", Font.BOLD, 18)
        );
        btnQuickSearch.setForeground(Color.WHITE);
        btnQuickSearch.setBackground(new Color(0, 102, 180));
        btnQuickSearch.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );
        btnQuickSearch.setFocusPainted(false);
        btnQuickSearch.setBorder(new RoundedBorder(15));
        btnQuickSearch.setBounds(835, 235, 105, 38);

        panelMain.add(btnQuickSearch);

        /*
         * Bảng loại phí
         */
        String[] columns = {
            "Mã phí",
            "Tên loại phí",
            "Đơn vị tính",
            "Đơn giá"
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

        tblServiceFee = new JTable(tableModel);
        tblServiceFee.setFont(
                new Font("Times New Roman", Font.PLAIN, 18)
        );
        tblServiceFee.setRowHeight(32);
        tblServiceFee.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );
        tblServiceFee.setDefaultRenderer(
                Object.class,
                new ServiceFeeTableRenderer()
        );

        JTableHeader tableHeader =
                tblServiceFee.getTableHeader();

        tableHeader.setFont(
                new Font("Times New Roman", Font.BOLD, 18)
        );
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setBackground(new Color(0, 65, 125));
        tableHeader.setReorderingAllowed(false);

        JScrollPane scrollPane =
                new JScrollPane(tblServiceFee);

        scrollPane.setBounds(220, 305, 870, 290);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(0, 65, 125)
                )
        );

        panelMain.add(scrollPane);

        JLabel lblCount = new JLabel("Tổng số loại phí: 0");
        lblCount.setName("lblCount");
        lblCount.setFont(
                new Font("Times New Roman", Font.BOLD, 18)
        );
        lblCount.setForeground(new Color(0, 51, 102));
        lblCount.setBounds(220, 605, 300, 30);

        panelMain.add(lblCount);

        /*
         * Sự kiện
         */
        btnAdd.addActionListener(evt -> addServiceFee());

        btnUpdate.addActionListener(
                evt -> updateServiceFee()
        );

        btnDelete.addActionListener(
                evt -> deleteServiceFee()
        );

        btnClear.addActionListener(
                evt -> clearForm()
        );

        btnSearch.addActionListener(
                evt -> searchServiceFee()
        );

        btnQuickSearch.addActionListener(
                evt -> searchServiceFee()
        );

        btnShowAll.addActionListener(evt -> {
            txtSearch.setText("");
            loadTable();
        });

        btnBack.addActionListener(evt -> dispose());

        tblServiceFee.getSelectionModel()
                .addListSelectionListener(evt -> {
                    if (!evt.getValueIsAdjusting()) {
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
        label.setForeground(new Color(30, 30, 30));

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
     * Hiển thị toàn bộ danh sách lên bảng.
     */
    private void loadTable() {
        List<ServiceFee> list =
                serviceFeeManager.getAll();

        displayList(list);
    }

    private void displayList(List<ServiceFee> list) {
        tableModel.setRowCount(0);

        for (ServiceFee serviceFee : list) {
            tableModel.addRow(new Object[]{
                serviceFee.getId(),
                serviceFee.getFeeName(),
                serviceFee.getUnit(),
                moneyFormat.format(
                        serviceFee.getUnitPrice()
                )
            });
        }

        updateCountLabel(list.size());
    }

    /*
     * Thêm loại phí.
     */
    private void addServiceFee() {
        ServiceFee serviceFee =
                getServiceFeeFromForm();

        if (serviceFee == null) {
            return;
        }

        boolean result =
                serviceFeeManager.insert(serviceFee);

        if (result) {
            showMessage(
                    "Thêm loại phí thành công.",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadTable();
            clearForm();
        } else {
            showMessage(
                    "Không thể thêm loại phí.",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /*
     * Sửa loại phí.
     */
    private void updateServiceFee() {
        if (txtId.getText().trim().isEmpty()) {
            showMessage(
                    "Vui lòng chọn loại phí cần sửa.",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        ServiceFee serviceFee =
                getServiceFeeFromForm();

        if (serviceFee == null) {
            return;
        }

        serviceFee.setId(
                Integer.parseInt(
                        txtId.getText().trim()
                )
        );

        boolean result =
                serviceFeeManager.update(serviceFee);

        if (result) {
            showMessage(
                    "Cập nhật loại phí thành công.",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadTable();
            clearForm();
        } else {
            showMessage(
                    "Không thể cập nhật loại phí.",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /*
     * Xóa loại phí.
     */
    private void deleteServiceFee() {
        if (txtId.getText().trim().isEmpty()) {
            showMessage(
                    "Vui lòng chọn loại phí cần xóa.",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc muốn xóa loại phí này không?",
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

        boolean result =
                serviceFeeManager.delete(id);

        if (result) {
            showMessage(
                    "Xóa loại phí thành công.",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadTable();
            clearForm();
        } else {
            showMessage(
                    "Không thể xóa loại phí.",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /*
     * Tìm kiếm loại phí theo tên.
     */
    private void searchServiceFee() {
        String keyword =
                txtSearch.getText().trim();

        if (keyword.isEmpty()) {
            showMessage(
                    "Vui lòng nhập tên loại phí cần tìm.",
                    JOptionPane.WARNING_MESSAGE
            );
            txtSearch.requestFocus();
            return;
        }

        List<ServiceFee> result =
                new ArrayList<>();

        for (ServiceFee serviceFee
                : serviceFeeManager.getAll()) {

            String feeName =
                    serviceFee.getFeeName();

            if (feeName != null
                    && feeName.toLowerCase()
                            .contains(
                                    keyword.toLowerCase()
                            )) {
                result.add(serviceFee);
            }
        }

        displayList(result);

        if (result.isEmpty()) {
            showMessage(
                    "Không tìm thấy loại phí phù hợp.",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    /*
     * Lấy dữ liệu trên form.
     */
    private ServiceFee getServiceFeeFromForm() {
        String feeName =
                txtFeeName.getText().trim();

        String unit =
                txtUnit.getText().trim();

        String unitPriceText =
                txtUnitPrice.getText()
                        .trim()
                        .replace(",", "");

        if (feeName.isEmpty()) {
            showMessage(
                    "Vui lòng nhập tên loại phí.",
                    JOptionPane.WARNING_MESSAGE
            );

            txtFeeName.requestFocus();
            return null;
        }

        if (unit.isEmpty()) {
            showMessage(
                    "Vui lòng nhập đơn vị tính.",
                    JOptionPane.WARNING_MESSAGE
            );

            txtUnit.requestFocus();
            return null;
        }

        if (unitPriceText.isEmpty()) {
            showMessage(
                    "Vui lòng nhập đơn giá.",
                    JOptionPane.WARNING_MESSAGE
            );

            txtUnitPrice.requestFocus();
            return null;
        }

        double unitPrice;

        try {
            unitPrice =
                    Double.parseDouble(unitPriceText);
        } catch (NumberFormatException exception) {
            showMessage(
                    "Đơn giá phải là một số hợp lệ.",
                    JOptionPane.WARNING_MESSAGE
            );

            txtUnitPrice.requestFocus();
            return null;
        }

        if (unitPrice <= 0) {
            showMessage(
                    "Đơn giá phải lớn hơn 0.",
                    JOptionPane.WARNING_MESSAGE
            );

            txtUnitPrice.requestFocus();
            return null;
        }

        ServiceFee serviceFee =
                new ServiceFee();

        serviceFee.setFeeName(feeName);
        serviceFee.setUnit(unit);
        serviceFee.setUnitPrice(unitPrice);

        return serviceFee;
    }

    /*
     * Đưa dữ liệu từ hàng được chọn lên form.
     */
    private void fillFormFromSelectedRow() {
        int selectedRow =
                tblServiceFee.getSelectedRow();

        if (selectedRow < 0) {
            return;
        }

        txtId.setText(
                tableModel.getValueAt(
                        selectedRow,
                        0
                ).toString()
        );

        txtFeeName.setText(
                tableModel.getValueAt(
                        selectedRow,
                        1
                ).toString()
        );

        txtUnit.setText(
                tableModel.getValueAt(
                        selectedRow,
                        2
                ).toString()
        );

        txtUnitPrice.setText(
                tableModel.getValueAt(
                        selectedRow,
                        3
                ).toString()
                        .replace(",", "")
        );

        btnAdd.setEnabled(false);
        btnUpdate.setEnabled(true);
        btnDelete.setEnabled(true);
    }

    /*
     * Xóa dữ liệu nhập.
     */
    private void clearForm() {
        txtId.setText("");
        txtFeeName.setText("");
        txtUnit.setText("");
        txtUnitPrice.setText("");

        tblServiceFee.clearSelection();

        btnAdd.setEnabled(true);
        btnUpdate.setEnabled(true);
        btnDelete.setEnabled(true);

        txtFeeName.requestFocus();
    }

    private void updateCountLabel(int count) {
        JPanel contentPanel =
                (JPanel) getContentPane();

        for (Component component
                : contentPanel.getComponents()) {

            if (component instanceof JLabel
                    && "lblCount".equals(
                            component.getName()
                    )) {

                JLabel label = (JLabel) component;

                label.setText(
                        "Tổng số loại phí: " + count
                );

                break;
            }
        }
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
     * Đổi màu xen kẽ các dòng trong bảng.
     */
    private static class ServiceFeeTableRenderer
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

    /*
     * Border bo tròn.
     */
    private static class RoundedBorder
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

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info
                    : UIManager
                            .getInstalledLookAndFeels()) {

                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(
                            info.getClassName()
                    );
                    break;
                }
            }
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | UnsupportedLookAndFeelException exception) {
        }

        SwingUtilities.invokeLater(() -> {
            new ServiceFeeForm().setVisible(true);
        });
    }
}
