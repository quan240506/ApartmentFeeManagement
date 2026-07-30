package view;

import manager.ApartmentManager;
import model.Apartment;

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

public class ApartmentForm extends JFrame {

    private final ApartmentManager apartmentManager;

    private JTextField txtId;
    private JTextField txtApartmentCode;
    private JTextField txtOwnerName;
    private JTextField txtFloor;
    private JTextField txtArea;
    private JTextField txtMoveInDate;
    private JTextField txtSearch;

    private JComboBox<String> cboStatus;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;
    private JButton btnSearch;
    private JButton btnShowAll;
    private JButton btnBack;

    private JTable tblApartment;
    private DefaultTableModel tableModel;

    private JLabel lblCount;

    private final SimpleDateFormat dateFormat =
            new SimpleDateFormat("dd/MM/yyyy");

    private final DecimalFormat areaFormat =
            new DecimalFormat("#,##0.##");

    public ApartmentForm() {
        apartmentManager = new ApartmentManager();

        dateFormat.setLenient(false);

        initComponents();
        loadTable();
        clearForm();

        setTitle("Quản lý căn hộ");
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1200, 720);

        JPanel panelMain = new JPanel();
        panelMain.setLayout(null);
        panelMain.setBackground(new Color(225, 238, 250));

        /*
         * Menu bên trái
         */
        JPanel panelMenu = new JPanel();
        panelMenu.setLayout(null);
        panelMenu.setBackground(new Color(0, 65, 125));
        panelMenu.setBounds(0, 0, 190, 690);

        JLabel lblMenuTitle = new JLabel(
                "<html><div style='text-align:center;'>"
                + "QUẢN LÝ<br>CĂN HỘ"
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
        btnBack.setBounds(15, 600, 160, 48);
        panelMenu.add(btnBack);

        panelMain.add(panelMenu);

        /*
         * Tiêu đề
         */
        JLabel lblTitle =
                new JLabel("QUẢN LÝ CĂN HỘ");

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
        lblTitle.setBounds(330, 15, 700, 50);

        panelMain.add(lblTitle);

        /*
         * Dòng 1
         */
        JLabel lblId = createLabel("ID:");
        lblId.setBounds(220, 85, 120, 35);
        panelMain.add(lblId);

        txtId = createTextField();
        txtId.setEditable(true);
        txtId.setBounds(350, 85, 180, 38);
        panelMain.add(txtId);

        JLabel lblApartmentCode =
                createLabel("Mã căn hộ:");

        lblApartmentCode.setBounds(620, 85, 125, 35);
        panelMain.add(lblApartmentCode);

        txtApartmentCode = createTextField();
        txtApartmentCode.setBounds(750, 85, 310, 38);
        panelMain.add(txtApartmentCode);

        /*
         * Dòng 2
         */
        JLabel lblOwnerName =
                createLabel("Tên chủ hộ:");

        lblOwnerName.setBounds(220, 145, 125, 35);
        panelMain.add(lblOwnerName);

        txtOwnerName = createTextField();
        txtOwnerName.setBounds(350, 145, 310, 38);
        panelMain.add(txtOwnerName);

        JLabel lblFloor = createLabel("Tầng:");
        lblFloor.setBounds(710, 145, 80, 35);
        panelMain.add(lblFloor);

        txtFloor = createTextField();
        txtFloor.setBounds(790, 145, 150, 38);
        panelMain.add(txtFloor);

        /*
         * Dòng 3
         */
        JLabel lblArea = createLabel("Diện tích:");
        lblArea.setBounds(220, 205, 125, 35);
        panelMain.add(lblArea);

        txtArea = createTextField();
        txtArea.setBounds(350, 205, 200, 38);
        panelMain.add(txtArea);

        JLabel lblAreaUnit = new JLabel("m²");
        lblAreaUnit.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        18
                )
        );
        lblAreaUnit.setBounds(560, 205, 40, 35);
        panelMain.add(lblAreaUnit);

        JLabel lblMoveInDate =
                createLabel("Ngày vào ở:");

        lblMoveInDate.setBounds(650, 205, 125, 35);
        panelMain.add(lblMoveInDate);

        txtMoveInDate = createTextField();
        txtMoveInDate.setBounds(780, 205, 200, 38);
        txtMoveInDate.setToolTipText("dd/MM/yyyy");
        panelMain.add(txtMoveInDate);

        JLabel lblDateFormat = new JLabel("(dd/MM/yyyy)");
        lblDateFormat.setFont(
                new Font(
                        "Times New Roman",
                        Font.ITALIC,
                        15
                )
        );
        lblDateFormat.setBounds(985, 205, 110, 35);
        panelMain.add(lblDateFormat);

        /*
         * Dòng 4
         */
        JLabel lblStatus =
                createLabel("Trạng thái:");

        lblStatus.setBounds(220, 265, 125, 35);
        panelMain.add(lblStatus);

        cboStatus = new JComboBox<>(
                new String[]{
                    "Đang ở",
                    "Còn trống",
                    "Đang sửa chữa",
                    "Tạm khóa"
                }
        );

        cboStatus.setFont(
                new Font(
                        "Times New Roman",
                        Font.PLAIN,
                        18
                )
        );
        cboStatus.setBounds(350, 265, 250, 38);
        panelMain.add(cboStatus);

        /*
         * Tìm kiếm
         */
        JLabel lblSearch =
                createLabel("Tìm theo mã căn hộ:");

        lblSearch.setBounds(650, 265, 170, 35);
        panelMain.add(lblSearch);

        txtSearch = createTextField();
        txtSearch.setBounds(825, 265, 230, 38);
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
        btnQuickSearch.setBounds(1060, 265, 100, 38);

        panelMain.add(btnQuickSearch);

        /*
         * Bảng căn hộ
         */
        String[] columns = {
            "ID",
            "Mã căn hộ",
            "Tên chủ hộ",
            "Tầng",
            "Diện tích",
            "Ngày vào ở",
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

        tblApartment = new JTable(tableModel);
        tblApartment.setFont(
                new Font(
                        "Times New Roman",
                        Font.PLAIN,
                        17
                )
        );
        tblApartment.setRowHeight(32);
        tblApartment.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );
        tblApartment.setDefaultRenderer(
                Object.class,
                new ApartmentTableRenderer()
        );

        JTableHeader header =
                tblApartment.getTableHeader();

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
                new JScrollPane(tblApartment);

        scrollPane.setBounds(215, 330, 940, 285);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(0, 65, 125)
                )
        );

        panelMain.add(scrollPane);

        lblCount = new JLabel("Tổng số căn hộ: 0");
        lblCount.setFont(
                new Font(
                        "Times New Roman",
                        Font.BOLD,
                        18
                )
        );
        lblCount.setForeground(new Color(0, 51, 102));
        lblCount.setBounds(215, 625, 300, 30);

        panelMain.add(lblCount);

        /*
         * Sự kiện
         */
        btnAdd.addActionListener(
                event -> addApartment()
        );

        btnUpdate.addActionListener(
                event -> updateApartment()
        );

        btnDelete.addActionListener(
                event -> deleteApartment()
        );

        btnClear.addActionListener(
                event -> clearForm()
        );

        btnSearch.addActionListener(
                event -> searchApartment()
        );

        btnQuickSearch.addActionListener(
                event -> searchApartment()
        );

        txtSearch.addActionListener(
                event -> searchApartment()
        );

        btnShowAll.addActionListener(event -> {
            txtSearch.setText("");
            loadTable();
        });

        btnBack.addActionListener(
                event -> dispose()
        );

        tblApartment.getSelectionModel()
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
        JTextField textField = new JTextField();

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

    private void loadTable() {
        displayList(apartmentManager.getAll());
    }

    private void displayList(List<Apartment> list) {
        tableModel.setRowCount(0);

        for (Apartment apartment : list) {
            tableModel.addRow(new Object[]{
                apartment.getId(),
                apartment.getApartmentCode(),
                apartment.getOwnerName(),
                apartment.getFloor(),
                areaFormat.format(
                        apartment.getArea()
                ),
                apartment.getMoveInDate() == null
                        ? ""
                        : dateFormat.format(
                                apartment.getMoveInDate()
                        ),
                apartment.getStatus()
            });
        }

        lblCount.setText(
                "Tổng số căn hộ: " + list.size()
        );
    }

    private Apartment getApartmentFromForm() {
        String apartmentCode =
                txtApartmentCode.getText().trim();

        String ownerName =
                txtOwnerName.getText().trim();

        String floorText =
                txtFloor.getText().trim();

        String areaText =
                txtArea.getText()
                        .trim()
                        .replace(",", ".");

        String moveInDateText =
                txtMoveInDate.getText().trim();

        if (apartmentCode.isEmpty()) {
            showMessage(
                    "Vui lòng nhập mã căn hộ.",
                    JOptionPane.WARNING_MESSAGE
            );

            txtApartmentCode.requestFocus();
            return null;
        }

        if (ownerName.isEmpty()) {
            showMessage(
                    "Vui lòng nhập tên chủ hộ.",
                    JOptionPane.WARNING_MESSAGE
            );

            txtOwnerName.requestFocus();
            return null;
        }

        int floor;

        try {
            floor = Integer.parseInt(floorText);
        } catch (NumberFormatException exception) {
            showMessage(
                    "Tầng phải là số nguyên.",
                    JOptionPane.WARNING_MESSAGE
            );

            txtFloor.requestFocus();
            return null;
        }

        if (floor < 0) {
            showMessage(
                    "Tầng không được nhỏ hơn 0.",
                    JOptionPane.WARNING_MESSAGE
            );

            txtFloor.requestFocus();
            return null;
        }

        double area;

        try {
            area = Double.parseDouble(areaText);
        } catch (NumberFormatException exception) {
            showMessage(
                    "Diện tích phải là số hợp lệ.",
                    JOptionPane.WARNING_MESSAGE
            );

            txtArea.requestFocus();
            return null;
        }

        if (area <= 0) {
            showMessage(
                    "Diện tích phải lớn hơn 0.",
                    JOptionPane.WARNING_MESSAGE
            );

            txtArea.requestFocus();
            return null;
        }

        Date moveInDate;

        try {
            moveInDate =
                    dateFormat.parse(moveInDateText);
        } catch (ParseException exception) {
            showMessage(
                    "Ngày vào ở phải đúng định dạng dd/MM/yyyy.",
                    JOptionPane.WARNING_MESSAGE
            );

            txtMoveInDate.requestFocus();
            return null;
        }

        if (moveInDate.after(new Date())) {
            showMessage(
                    "Ngày vào ở không được lớn hơn hôm nay.",
                    JOptionPane.WARNING_MESSAGE
            );

            txtMoveInDate.requestFocus();
            return null;
        }

        Apartment apartment = new Apartment();

        apartment.setApartmentCode(
                apartmentCode.toUpperCase(
                        Locale.ROOT
                )
        );
        apartment.setOwnerName(
                capitalizeWords(ownerName)
        );
        apartment.setFloor(floor);
        apartment.setArea(area);
        apartment.setMoveInDate(moveInDate);
        apartment.setStatus(
                cboStatus.getSelectedItem().toString()
        );

        return apartment;
    }

    private void addApartment() {
        Apartment apartment =
                getApartmentFromForm();

        if (apartment == null) {
            return;
        }

        if (isDuplicateApartmentCode(
                apartment.getApartmentCode(),
                0
        )) {
            showMessage(
                    "Mã căn hộ đã tồn tại.",
                    JOptionPane.WARNING_MESSAGE
            );

            txtApartmentCode.requestFocus();
            return;
        }

        if (apartmentManager.insert(apartment)) {
            showMessage(
                    "Thêm căn hộ thành công.",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadTable();
            clearForm();
        } else {
            showMessage(
                    "Không thể thêm căn hộ.",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void updateApartment() {
        if (txtId.getText().trim().isEmpty()) {
            showMessage(
                    "Vui lòng chọn căn hộ cần sửa.",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        Apartment apartment =
                getApartmentFromForm();

        if (apartment == null) {
            return;
        }

        int id = Integer.parseInt(
                txtId.getText().trim()
        );

        if (isDuplicateApartmentCode(
                apartment.getApartmentCode(),
                id
        )) {
            showMessage(
                    "Mã căn hộ đã được sử dụng.",
                    JOptionPane.WARNING_MESSAGE
            );

            txtApartmentCode.requestFocus();
            return;
        }

        apartment.setId(id);

        if (apartmentManager.update(apartment)) {
            showMessage(
                    "Cập nhật căn hộ thành công.",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadTable();
            clearForm();
        } else {
            showMessage(
                    "Không thể cập nhật căn hộ.",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void deleteApartment() {
        if (txtId.getText().trim().isEmpty()) {
            showMessage(
                    "Vui lòng chọn căn hộ cần xóa.",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc muốn xóa căn hộ này không?",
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

        if (apartmentManager.delete(id)) {
            showMessage(
                    "Xóa căn hộ thành công.",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadTable();
            clearForm();
        } else {
            showMessage(
                    "Không thể xóa căn hộ.",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void searchApartment() {
        String keyword =
                txtSearch.getText().trim();

        if (keyword.isEmpty()) {
            showMessage(
                    "Vui lòng nhập mã căn hộ cần tìm.",
                    JOptionPane.WARNING_MESSAGE
            );

            txtSearch.requestFocus();
            return;
        }

        List<Apartment> result =
                new ArrayList<>();

        for (Apartment apartment
                : apartmentManager.getAll()) {

            String apartmentCode =
                    apartment.getApartmentCode();

            if (apartmentCode != null
                    && apartmentCode
                            .toLowerCase(Locale.ROOT)
                            .contains(
                                    keyword.toLowerCase(
                                            Locale.ROOT
                                    )
                            )) {

                result.add(apartment);
            }
        }

        displayList(result);

        if (result.isEmpty()) {
            showMessage(
                    "Không tìm thấy căn hộ phù hợp.",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private boolean isDuplicateApartmentCode(
            String apartmentCode,
            int ignoredId
    ) {
        for (Apartment apartment
                : apartmentManager.getAll()) {

            if (apartment.getId() != ignoredId
                    && apartment.getApartmentCode() != null
                    && apartment.getApartmentCode()
                            .equalsIgnoreCase(
                                    apartmentCode
                            )) {

                return true;
            }
        }

        return false;
    }

    private void fillFormFromSelectedRow() {
        int row = tblApartment.getSelectedRow();

        if (row < 0) {
            return;
        }

        txtId.setText(
                getTableValue(row, 0)
        );

        txtApartmentCode.setText(
                getTableValue(row, 1)
        );

        txtOwnerName.setText(
                getTableValue(row, 2)
        );

        txtFloor.setText(
                getTableValue(row, 3)
        );

        txtArea.setText(
                getTableValue(row, 4)
                        .replace(",", "")
        );

        txtMoveInDate.setText(
                getTableValue(row, 5)
        );

        cboStatus.setSelectedItem(
                getTableValue(row, 6)
        );

        btnAdd.setEnabled(false);
        btnUpdate.setEnabled(true);
        btnDelete.setEnabled(true);
    }

    private String getTableValue(
            int row,
            int column
    ) {
        Object value =
                tableModel.getValueAt(row, column);

        return value == null
                ? ""
                : value.toString();
    }

    private void clearForm() {
        txtId.setText("");
        txtApartmentCode.setText("");
        txtOwnerName.setText("");
        txtFloor.setText("");
        txtArea.setText("");
        txtSearch.setText("");

        txtMoveInDate.setText(
                dateFormat.format(new Date())
        );

        cboStatus.setSelectedItem("Đang ở");

        tblApartment.clearSelection();

        btnAdd.setEnabled(true);
        btnUpdate.setEnabled(false);
        btnDelete.setEnabled(false);

        txtApartmentCode.requestFocus();
    }

    private String capitalizeWords(String value) {
        String normalized =
                value.trim()
                        .toLowerCase(Locale.ROOT);

        if (normalized.isEmpty()) {
            return normalized;
        }

        String[] words =
                normalized.split("\\s+");

        StringBuilder result =
                new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(
                        Character.toUpperCase(
                                word.charAt(0)
                        )
                );

                if (word.length() > 1) {
                    result.append(
                            word.substring(1)
                    );
                }

                result.append(' ');
            }
        }

        return result.toString().trim();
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

    private static class ApartmentTableRenderer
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