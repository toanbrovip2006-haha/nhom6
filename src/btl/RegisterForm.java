package btl;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class RegisterForm extends JFrame {

    // ================= COMPONENT =================
    private JTextField txtUser;

    private JPasswordField txtPass;

    private JPasswordField txtConfirm;

    private JComboBox<String> cboRole;

    private JButton btnRegister;

    private JButton btnBack;

    // ================= CONSTRUCTOR =================
    public RegisterForm() {

        initUI();

        setVisible(true);
    }

    // ================= UI =================
    private void initUI() {

        setTitle("REGISTER SYSTEM");

        setSize(750, 500);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setResizable(false);

        setLayout(new BorderLayout());

        // ================= LEFT PANEL =================
        JPanel left =
                new JPanel(new BorderLayout());

        left.setPreferredSize(
                new Dimension(320, 500)
        );

        left.setBackground(
                new Color(30, 58, 138)
        );

        JLabel lblBrand =
                new JLabel(

                        "<html><center>"
                        + "<h1 style='color:white'>HaUI</h1>"
                        + "<p style='color:#ddd'>ĐĂNG KÝ TÀI KHOẢN</p>"
                        + "</center></html>",

                        SwingConstants.CENTER
                );

        left.add(lblBrand);

        // ================= RIGHT PANEL =================
        JPanel right =
                new JPanel(null);

        right.setBackground(Color.WHITE);

        // ================= TITLE =================
        JLabel lblTitle =
                new JLabel(
                        "TẠO TÀI KHOẢN"
                );

        lblTitle.setBounds(
                40,
                30,
                300,
                35
        );

        lblTitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        22
                )
        );

        lblTitle.setForeground(
                new Color(196, 16, 46)
        );

        right.add(lblTitle);

        // ================= USERNAME =================
        JLabel lblUser =
                new JLabel("Username");

        lblUser.setBounds(
                40,
                90,
                300,
                20
        );

        right.add(lblUser);

        txtUser =
                new JTextField();

        txtUser.setBounds(
                40,
                115,
                300,
                35
        );

        right.add(txtUser);

        // ================= PASSWORD =================
        JLabel lblPass =
                new JLabel("Password");

        lblPass.setBounds(
                40,
                165,
                300,
                20
        );

        right.add(lblPass);

        txtPass =
                new JPasswordField();

        txtPass.setBounds(
                40,
                190,
                300,
                35
        );

        right.add(txtPass);

        // ================= CONFIRM =================
        JLabel lblConfirm =
                new JLabel("Confirm Password");

        lblConfirm.setBounds(
                40,
                240,
                300,
                20
        );

        right.add(lblConfirm);

        txtConfirm =
                new JPasswordField();

        txtConfirm.setBounds(
                40,
                265,
                300,
                35
        );

        right.add(txtConfirm);

        // ================= ROLE =================
        JLabel lblRole =
                new JLabel("Role");

        lblRole.setBounds(
                40,
                315,
                300,
                20
        );

        right.add(lblRole);

        cboRole =
                new JComboBox<>(
                        new String[]{
                                "Teacher",
                                "SinhVien"
                        }
                );

        cboRole.setBounds(
                40,
                340,
                300,
                35
        );

        right.add(cboRole);

        // ================= REGISTER =================
        btnRegister =
                new JButton(
                        "REGISTER"
                );

        btnRegister.setBounds(
                40,
                400,
                140,
                40
        );

        btnRegister.setBackground(
                new Color(196, 16, 46)
        );

        btnRegister.setForeground(Color.WHITE);

        btnRegister.setFocusPainted(false);

        right.add(btnRegister);

        // ================= BACK =================
        btnBack =
                new JButton(
                        "BACK"
                );

        btnBack.setBounds(
                200,
                400,
                140,
                40
        );

        right.add(btnBack);

        // ================= ADD =================
        add(left, BorderLayout.WEST);

        add(right, BorderLayout.CENTER);

        // ================= EVENT =================
        btnRegister.addActionListener(e -> {

            register();
        });

        btnBack.addActionListener(e -> {

            dispose();
        });
    }

    // ================= REGISTER =================
    private void register() {

        String user =
                txtUser.getText().trim();

        String pass =
                new String(
                        txtPass.getPassword()
                );

        String confirm =
                new String(
                        txtConfirm.getPassword()
                );

        String role =
                cboRole.getSelectedItem()
                        .toString();

        // ================= EMPTY =================
        if (user.isEmpty()
                || pass.isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Vui lòng nhập đầy đủ thông tin!"
            );

            return;
        }

        // ================= CONFIRM =================
        if (!pass.equals(confirm)) {

            JOptionPane.showMessageDialog(

                    this,

                    "Mật khẩu nhập lại không khớp!"
            );

            return;
        }

        // ================= CHECK USER =================
        if (AccountFile.usernameExists(user)) {

            JOptionPane.showMessageDialog(

                    this,

                    "Username đã tồn tại!"
            );

            return;
        }

        // ================= MA SV =================
        String maSV = "";

        if (role.equalsIgnoreCase("SinhVien")) {

            ArrayList<SinhVien> ds =
                    FileUtil.readFile();

            maSV =
                    AccountFile.timMaSVChuaGan(ds);

            if (maSV == null) {

                JOptionPane.showMessageDialog(

                        this,

                        "Không còn sinh viên chưa có tài khoản!"
                );

                return;
            }
        }

        // ================= SAVE =================
        TaiKhoan tk =
                new TaiKhoan(

                        user,

                        pass,

                        role,

                        maSV
                );

        AccountFile.saveAccount(tk);

        // ================= SUCCESS =================
        String msg =
                "Đăng ký thành công!";

        if (!maSV.isEmpty()) {

            msg +=
                    "\nMã SV được gán: "
                    + maSV;
        }

        JOptionPane.showMessageDialog(

                this,

                msg
        );

        dispose();
    }
}