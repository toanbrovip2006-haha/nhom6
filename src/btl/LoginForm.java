package btl;

import javax.swing.*;
import java.awt.*;

public class LoginForm extends JFrame {

    private JTextField txtUser;
    private JPasswordField txtPass;

    private int failCount = 0;
    private final int MAX_FAIL = 3;

    private JButton btnLogin;

    public LoginForm() {

        initUI();

        setVisible(true);
    }

    private void initUI() {

        setTitle("LOGIN SYSTEM");

        setSize(800, 500);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel bg = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                Graphics2D g2 =
                        (Graphics2D) g;

                GradientPaint gp =
                        new GradientPaint(

                                0,
                                0,
                                new Color(30, 58, 138),

                                getWidth(),
                                getHeight(),

                                new Color(196, 16, 46)
                        );

                g2.setPaint(gp);

                g2.fillRect(
                        0,
                        0,
                        getWidth(),
                        getHeight()
                );
            }
        };

        bg.setLayout(new GridBagLayout());

        setContentPane(bg);

        JPanel card = new JPanel(null);

        card.setPreferredSize(
                new Dimension(380, 400)
        );

        card.setBackground(Color.WHITE);

        JLabel lblTitle =
                new JLabel(
                        "LOGIN SYSTEM",
                        SwingConstants.CENTER
                );

        lblTitle.setBounds(
                60,
                20,
                260,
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

        card.add(lblTitle);

        JLabel lblSub =
                new JLabel(

                        "Quản lý sinh viên Java Swing",

                        SwingConstants.CENTER
                );

        lblSub.setBounds(
                20,
                55,
                340,
                20
        );

        lblSub.setForeground(Color.GRAY);

        lblSub.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        12
                )
        );

        card.add(lblSub);

        // ===== USERNAME =====
        txtUser = new JTextField();

        txtUser.setBounds(
                50,
                100,
                280,
                45
        );

        txtUser.setBorder(
                BorderFactory.createTitledBorder(
                        "Username"
                )
        );

        card.add(txtUser);

        // ===== PASSWORD =====
        txtPass = new JPasswordField();

        txtPass.setBounds(
                50,
                160,
                280,
                45
        );

        txtPass.setBorder(
                BorderFactory.createTitledBorder(
                        "Password"
                )
        );

        card.add(txtPass);

        // ===== LOGIN =====
        btnLogin =
                new JButton("LOGIN");

        btnLogin.setBounds(
                50,
                225,
                280,
                40
        );

        btnLogin.setBackground(
                new Color(196, 16, 46)
        );

        btnLogin.setForeground(Color.WHITE);

        btnLogin.setFocusPainted(false);

        card.add(btnLogin);

        // ===== REGISTER =====
        JButton btnRegister =
                new JButton("REGISTER");

        btnRegister.setBounds(
                50,
                275,
                280,
                32
        );

        card.add(btnRegister);

        // ===== DEMO =====
        JButton btnDemo =
                new JButton("DEMO ACCOUNTS");

        btnDemo.setBounds(
                50,
                320,
                280,
                28
        );

        card.add(btnDemo);

        bg.add(card);


        // LOGIN
        btnLogin.addActionListener(e -> {

            login();
        });

        txtPass.addActionListener(e -> {

            login();
        });

        // REGISTER
        btnRegister.addActionListener(e -> {

            new RegisterForm();
        });

        // DEMO
        btnDemo.addActionListener(e -> {

            showDemo();
        });
    }

    private void login() {

        String user =
                txtUser.getText().trim();

        String pass =
                new String(
                        txtPass.getPassword()
                ).trim();

        if (user.isEmpty()
                || pass.isEmpty()) {

            JOptionPane.showMessageDialog(

                    this,

                    "Vui lòng nhập đầy đủ thông tin!"
            );

            return;
        }

        boolean check = false;

        for (TaiKhoan tk
                : AccountFile.readAccount()) {

            if (tk.getUsername()
                    .trim()
                    .equalsIgnoreCase(user)

                    &&

                    tk.getPassword()
                            .trim()
                            .equals(pass)) {

                check = true;

                failCount = 0;

                JOptionPane.showMessageDialog(

                        this,

                        "Đăng nhập thành công!"
                );

                new TrangChuForm(

                        tk.getRole(),

                        tk.getUsername(),

                        tk.getMaSV()
                );

                dispose();

                return;
            }
        }

        if (!check) {

            failCount++;

            JOptionPane.showMessageDialog(

                    this,

                    "Sai tài khoản hoặc mật khẩu!\n"
                            + "Lần sai: "
                            + failCount
                            + "/"
                            + MAX_FAIL,

                    "WARNING",

                    JOptionPane.WARNING_MESSAGE
            );

            txtPass.setText("");

            if (failCount >= MAX_FAIL) {

                JOptionPane.showMessageDialog(

                        this,

                        "Bạn đã nhập sai quá 3 lần!\n"
                                + "Hệ thống bị khóa."
                );

                txtUser.setEnabled(false);

                txtPass.setEnabled(false);

                btnLogin.setEnabled(false);
            }
        }
    }

    private void showDemo() {

        String msg =

                "===== TÀI KHOẢN DEMO =====\n\n"

                        + "TEACHER\n"

                        + "User: teacher\n"

                        + "Pass: teacher123\n\n"
                + "SINH VIÊN\n"
            + "User: sv001\n"
            + "Pass: sv001123\n\n";


        JOptionPane.showMessageDialog(

                this,

                msg,

                "Demo Accounts",

                JOptionPane.INFORMATION_MESSAGE
        );
    }
}