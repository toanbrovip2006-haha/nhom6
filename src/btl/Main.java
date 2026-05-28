package btl;

import javax.swing.SwingUtilities;
import java.io.File;
import java.util.ArrayList;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        resetStudentFile();

        resetAccountFile();

        SwingUtilities.invokeLater(() -> {

            new LoginForm();
        });
    }

    private static void resetStudentFile() {

        String path =
                System.getProperty("user.dir")
                        + File.separator
                        + "data.txt";

        File file = new File(path);

        // XÓA FILE CŨ
        if (file.exists()) {

            file.delete();
        }

        // TẠO FILE MỚI
        createStudentData();
    }

    private static void resetAccountFile() {

        String path =
                System.getProperty("user.dir")
                        + File.separator
                        + "account.txt";

        File file = new File(path);

        // XÓA FILE CŨ
        if (file.exists()) {

            file.delete();
        }

        // TẠO FILE MỚI
        createDemoAccounts();
    }

    private static void createStudentData() {

        String[] ho = {

                "Nguyễn", "Trần", "Lê", "Phạm", "Hoàng",
                "Vũ", "Đặng", "Bùi", "Đỗ", "Hồ",
                "Dương", "Lý", "Đinh", "Phan", "Mai",
                "Tô", "Cao", "Lưu", "Từ", "Thái"
        };

        String[] dem = {

                "Văn", "Thị", "Minh", "Thanh", "Hữu",
                "Thành", "Ngọc", "Quốc", "Anh", "Thu",
                "Đức", "Trung", "Hải", "Tuấn", "Khánh",
                "Gia", "Bảo", "Quang", "Xuân", "Hoàng"
        };

        String[] ten = {

                "An", "Bình", "Cường", "Dũng", "Đức",
                "Phương", "Giang", "Hoa", "Hùng", "Huy",
                "Khang", "Khôi", "Linh", "Long", "Mai",
                "Nam", "Ngọc", "Phúc", "Quân", "Sơn",
                "Tâm", "Trang", "Trung", "Tùng", "Uyên",
                "Việt", "Vinh", "Vy", "Yến", "Anh"
        };

        Random rd = new Random();

        ArrayList<SinhVien> ds =
                new ArrayList<>();

        // TẠO 100 SINH VIÊN
        for (int i = 1; i <= 150; i++) {

            String ma =
                    String.format("SV%03d", i);

            String hoTen =

                    ho[rd.nextInt(ho.length)]
                            + " "

                            + dem[rd.nextInt(dem.length)]
                            + " "

                            + ten[rd.nextInt(ten.length)];

            double java =
                    lamTron(
                            4 + rd.nextDouble() * 6
                    );

            double web =
                    lamTron(
                            4 + rd.nextDouble() * 6
                    );

            double html =
                    lamTron(
                            4 + rd.nextDouble() * 6
                    );

            SinhVien sv =
                    new SinhVien(

                            ma,

                            hoTen,

                            java,

                            web,

                            html
                    );

            ds.add(sv);
        }

        // LƯU FILE
        FileUtil.writeFile(ds);
    }

    private static void createDemoAccounts() {

        // TEACHER
        AccountFile.saveAccount(

                new TaiKhoan(

                        "teacher",

                        "teacher123",

                        "Teacher",

                        ""
                )
        );

        // SINH VIÊN 1
        AccountFile.saveAccount(

                new TaiKhoan(

                        "sv001",

                        "sv001123",

                        "SinhVien",

                        "SV001"
                )
        );

        // SINH VIÊN 2
        AccountFile.saveAccount(

                new TaiKhoan(

                        "sv002",

                        "sv002123",

                        "SinhVien",

                        "SV002"
                )
        );
    }

    private static double lamTron(double d) {

        return Math.round(d * 10.0) / 10.0;
    }
}