package btl;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class TrangChuForm extends JFrame {

    // ================= DATA =================
    private ArrayList<SinhVien> ds;

    private String role;
    private String username;
    private String maSV;

    // ================= CARD =================
    private CardLayout cardLayout;
    private JPanel mainPanel;

    // ================= FORM =================
    private JTextField txtMa;
    private JTextField txtTen;
    private JTextField txtJava;
    private JTextField txtWeb;
    private JTextField txtHTML;

    // ================= TABLE =================
    private JTable table;
    private DefaultTableModel model;

    private int selectedIndex = -1;

    // ================= CONSTRUCTOR =================
    public TrangChuForm(
            String role,
            String username,
            String maSV
    ) {

        this.role = role;
        this.username = username;
        this.maSV = maSV;

        ds = FileUtil.readFile();

        initUI();

        setVisible(true);
    }

    // ================= UI =================
    private void initUI() {

        setTitle("QUẢN LÝ SINH VIÊN");

        setSize(1100, 650);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        add(createHeader(), BorderLayout.NORTH);

        // ================= ROLE =================
        if (role.equalsIgnoreCase("SinhVien")) {

            add(buildStudentUI(), BorderLayout.CENTER);

        } else {

            add(buildTeacherUI(), BorderLayout.CENTER);
        }
    }

    // ================= HEADER =================
    private JPanel createHeader() {

        JPanel header =
                new JPanel(new BorderLayout());

        header.setBackground(
                new Color(30, 58, 138)
        );

        header.setPreferredSize(
                new Dimension(1100, 60)
        );

        JLabel lblTitle =
                new JLabel(
                        "HỆ THỐNG QUẢN LÝ SINH VIÊN"
                );

        lblTitle.setForeground(Color.WHITE);

        lblTitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        20
                )
        );

        lblTitle.setBorder(
                BorderFactory.createEmptyBorder(
                        10,
                        15,
                        10,
                        10
                )
        );

        JLabel lblUser =
                new JLabel(
                        "Xin chào: "
                                + username
                                + " ("
                                + role
                                + ")"
                );

        lblUser.setForeground(Color.WHITE);

        lblUser.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        JButton btnLogout =
                new JButton("Đăng xuất");

        btnLogout.setBackground(
                new Color(220, 53, 69)
        );

        btnLogout.setForeground(Color.WHITE);

        btnLogout.setFocusPainted(false);

        btnLogout.addActionListener(e -> {

            new LoginForm();

            dispose();
        });

        header.add(lblTitle, BorderLayout.WEST);

        header.add(lblUser, BorderLayout.CENTER);

        header.add(btnLogout, BorderLayout.EAST);

        return header;
    }

    // ================= STUDENT UI =================
    private JPanel buildStudentUI() {

        JPanel panel =
                new JPanel(new BorderLayout());

        JTextArea area =
                new JTextArea();

        area.setEditable(false);

        area.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        16
                )
        );

        SinhVien found = null;

        for (SinhVien sv : ds) {

            if (sv.getMaSV()
                    .equalsIgnoreCase(maSV)) {

                found = sv;

                break;
            }
        }

        if (found != null) {

            area.setText(

                    "===== THÔNG TIN SINH VIÊN =====\n\n"

                            + "Mã SV: "
                            + found.getMaSV()
                            + "\n\n"

                            + "Họ tên: "
                            + found.getHoTen()
                            + "\n\n"

                            + "Điểm Java: "
                            + found.getDiemJava()
                            + "\n\n"

                            + "Điểm Web: "
                            + found.getDiemWeb()
                            + "\n\n"

                            + "Điểm HTML: "
                            + found.getDiemHTML()
                            + "\n\n"

                            + "Điểm trung bình: "
                            + found.tinhTB()
                            + "\n\n"

                            + "Xếp loại: "
                            + found.xepLoai()
            );

        } else {

            area.setText(
                    "Không tìm thấy sinh viên!"
            );
        }

        panel.add(
                new JScrollPane(area),
                BorderLayout.CENTER
        );

        return panel;
    }

    // ================= TEACHER UI =================
    private JPanel buildTeacherUI() {

        JPanel root =
                new JPanel(new BorderLayout());

        // ================= MENU =================
        JPanel menu =
                new JPanel();

        menu.setPreferredSize(
                new Dimension(180, 0)
        );

        menu.setBackground(
                new Color(15, 23, 42)
        );

        menu.setLayout(
                new GridLayout(10, 1, 8, 8)
        );

        JButton btnQL =
                createMenuButton(
                        "Quản lý"
                );

        JButton btnTK =
                createMenuButton(
                        "Tìm kiếm"
                );

        menu.add(btnQL);

        menu.add(btnTK);

        // ================= MAIN =================
        cardLayout =
                new CardLayout();

        mainPanel =
                new JPanel(cardLayout);

        mainPanel.add(
                buildQuanLyPanel(),
                "QL"
        );

        mainPanel.add(
                buildTimKiemPanel(),
                "TK"
        );

        btnQL.addActionListener(e -> {

            cardLayout.show(
                    mainPanel,
                    "QL"
            );
        });

        btnTK.addActionListener(e -> {

            cardLayout.show(
                    mainPanel,
                    "TK"
            );
        });

        root.add(menu, BorderLayout.WEST);

        root.add(mainPanel, BorderLayout.CENTER);

        return root;
    }

    // ================= QUẢN LÝ =================
    private JPanel buildQuanLyPanel() {

        JPanel panel =
                new JPanel(null);

        JLabel title =
                new JLabel(
                        "QUẢN LÝ SINH VIÊN"
                );

        title.setBounds(
                20,
                10,
                300,
                30
        );

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        20
                )
        );

        panel.add(title);

        // ================= INPUT =================
        txtMa = new JTextField();
        txtTen = new JTextField();

        txtJava = new JTextField();
        txtWeb = new JTextField();
        txtHTML = new JTextField();

        txtMa.setBorder(
                BorderFactory.createTitledBorder(
                        "Mã SV"
                )
        );

        txtTen.setBorder(
                BorderFactory.createTitledBorder(
                        "Họ tên"
                )
        );

        txtJava.setBorder(
                BorderFactory.createTitledBorder(
                        "Java"
                )
        );

        txtWeb.setBorder(
                BorderFactory.createTitledBorder(
                        "Web"
                )
        );

        txtHTML.setBorder(
                BorderFactory.createTitledBorder(
                        "HTML"
                )
        );

        txtMa.setBounds(20, 60, 140, 50);

        txtTen.setBounds(170, 60, 220, 50);

        txtJava.setBounds(400, 60, 100, 50);

        txtWeb.setBounds(510, 60, 100, 50);

        txtHTML.setBounds(620, 60, 100, 50);

        panel.add(txtMa);
        panel.add(txtTen);

        panel.add(txtJava);
        panel.add(txtWeb);
        panel.add(txtHTML);

        // ================= BUTTON =================
        JButton btnAdd =
                new JButton("Thêm");

        JButton btnEdit =
                new JButton("Sửa");

        JButton btnDelete =
                new JButton("Xóa");

        JButton btnSave =
                new JButton("Lưu File");

        btnAdd.setBounds(740, 65, 80, 35);

        btnEdit.setBounds(830, 65, 80, 35);

        btnDelete.setBounds(920, 65, 80, 35);

        btnSave.setBounds(1010, 65, 90, 35);

        panel.add(btnAdd);
        panel.add(btnEdit);

        panel.add(btnDelete);
        panel.add(btnSave);

        // ================= TABLE =================
        model =
                new DefaultTableModel(

                        new Object[]{

                                "Mã SV",

                                "Họ tên",

                                "Java",

                                "Web",

                                "HTML",

                                "TB",

                                "Xếp loại"
                        },

                        0
                );

        table =
                new JTable(model);

        JScrollPane sp =
                new JScrollPane(table);

        sp.setBounds(
                20,
                140,
                1060,
                420
        );

        panel.add(sp);

        refreshTable();

        // ================= CLICK TABLE =================
        table.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseClicked(MouseEvent e) {

                        selectedIndex =
                                table.getSelectedRow();

                        SinhVien sv =
                                ds.get(selectedIndex);

                        txtMa.setText(
                                sv.getMaSV()
                        );

                        txtTen.setText(
                                sv.getHoTen()
                        );

                        txtJava.setText(
                                String.valueOf(
                                        sv.getDiemJava()
                                )
                        );

                        txtWeb.setText(
                                String.valueOf(
                                        sv.getDiemWeb()
                                )
                        );

                        txtHTML.setText(
                                String.valueOf(
                                        sv.getDiemHTML()
                                )
                        );
                    }
                }
        );

        // ================= ADD =================
        btnAdd.addActionListener(e -> {

            try {

                SinhVien sv =
                        readForm();

                ds.add(sv);

                refreshTable();

                clearForm();

                JOptionPane.showMessageDialog(
                        this,
                        "Thêm thành công!"
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Dữ liệu không hợp lệ!"
                );
            }
        });

        // ================= EDIT =================
        btnEdit.addActionListener(e -> {

            if (selectedIndex >= 0) {

                try {

                    ds.set(
                            selectedIndex,
                            readForm()
                    );

                    refreshTable();

                    JOptionPane.showMessageDialog(
                            this,
                            "Cập nhật thành công!"
                    );

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Lỗi dữ liệu!"
                    );
                }
            }
        });

        // ================= DELETE =================
        btnDelete.addActionListener(e -> {

            if (selectedIndex >= 0) {

                int choose =
                        JOptionPane.showConfirmDialog(

                                this,

                                "Bạn có chắc muốn xóa?",

                                "Xác nhận",

                                JOptionPane.YES_NO_OPTION
                        );

                if (choose ==
                        JOptionPane.YES_OPTION) {

                    ds.remove(selectedIndex);

                    refreshTable();

                    clearForm();

                    JOptionPane.showMessageDialog(
                            this,
                            "Đã xóa!"
                    );
                }
            }
        });

        // ================= SAVE =================
        btnSave.addActionListener(e -> {

            FileUtil.writeFile(ds);

            JOptionPane.showMessageDialog(
                    this,
                    "Lưu file thành công!"
            );
        });

        return panel;
    }

    // ================= TÌM KIẾM =================
    private JPanel buildTimKiemPanel() {

        JPanel panel =
                new JPanel(null);

        JLabel lblTitle =
                new JLabel("TÌM KIẾM SINH VIÊN");

        lblTitle.setBounds(
                20,
                20,
                300,
                30
        );

        lblTitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        22
                )
        );

        panel.add(lblTitle);

        JTextField txtSearch =
                new JTextField();

        txtSearch.setBounds(
                20,
                80,
                300,
                40
        );

        panel.add(txtSearch);

        JButton btnSearch =
                new JButton("Tìm kiếm");

        btnSearch.setBounds(
                340,
                80,
                120,
                40
        );

        panel.add(btnSearch);

        JTextArea area =
                new JTextArea();

        area.setEditable(false);

        area.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        15
                )
        );

        JScrollPane sp =
                new JScrollPane(area);

        sp.setBounds(
                20,
                150,
                1000,
                380
        );

        panel.add(sp);

        btnSearch.addActionListener(e -> {

            String keyword =
                    txtSearch.getText()
                            .trim()
                            .toLowerCase();

            StringBuilder sb =
                    new StringBuilder();

            for (SinhVien sv : ds) {

                if (sv.getMaSV()
                        .toLowerCase()
                        .contains(keyword)

                        ||

                        sv.getHoTen()
                                .toLowerCase()
                                .contains(keyword)) {

                    sb.append(
                            "Mã SV: "
                                    + sv.getMaSV()
                                    + "\n"
                    );

                    sb.append(
                            "Họ tên: "
                                    + sv.getHoTen()
                                    + "\n"
                    );

                    sb.append(
                            "Java: "
                                    + sv.getDiemJava()
                                    + "\n"
                    );

                    sb.append(
                            "Web: "
                                    + sv.getDiemWeb()
                                    + "\n"
                    );

                    sb.append(
                            "HTML: "
                                    + sv.getDiemHTML()
                                    + "\n"
                    );

                    sb.append(
                            "TB: "
                                    + sv.tinhTB()
                                    + "\n"
                    );

                    sb.append(
                            "Xếp loại: "
                                    + sv.xepLoai()
                                    + "\n"
                    );

                }
            }

            if (sb.length() == 0) {

                area.setText(
                        "Không tìm thấy sinh viên!"
                );

            } else {

                area.setText(
                        sb.toString()
                );
            }
        });

        return panel;
    }

    // ================= MENU BUTTON =================
    private JButton createMenuButton(
            String text
    ) {

        JButton btn =
                new JButton(text);

        btn.setBackground(
                new Color(30, 41, 59)
        );

        btn.setForeground(Color.WHITE);

        btn.setFocusPainted(false);

        return btn;
    }

    // ================= READ FORM =================
    private SinhVien readForm() {

        return new SinhVien(

                txtMa.getText().trim(),

                txtTen.getText().trim(),

                Double.parseDouble(
                        txtJava.getText().trim()
                ),

                Double.parseDouble(
                        txtWeb.getText().trim()
                ),

                Double.parseDouble(
                        txtHTML.getText().trim()
                )
        );
    }

    // ================= CLEAR =================
    private void clearForm() {

        txtMa.setText("");

        txtTen.setText("");

        txtJava.setText("");

        txtWeb.setText("");

        txtHTML.setText("");
    }

    // ================= REFRESH =================
    private void refreshTable() {

        model.setRowCount(0);

        for (SinhVien sv : ds) {

            model.addRow(

                    new Object[]{

                            sv.getMaSV(),

                            sv.getHoTen(),

                            sv.getDiemJava(),

                            sv.getDiemWeb(),

                            sv.getDiemHTML(),

                            sv.tinhTB(),

                            sv.xepLoai()
                    }
            );
        }
    }
}