package btl;

import java.io.*;
import java.util.ArrayList;

public class AccountFile {

    // ================= PATH =================
    private static String getPath() {

        return System.getProperty("user.dir")
                + File.separator
                + "account.txt";
    }

    // ================= SAVE ACCOUNT =================
    public static void saveAccount(TaiKhoan tk) {

        try {

            BufferedWriter bw =
                    new BufferedWriter(

                            new OutputStreamWriter(

                                    new FileOutputStream(
                                            getPath(),
                                            true
                                    ),

                                    "UTF-8"
                            )
                    );

            bw.write(tk.toString());

            bw.newLine();

            bw.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // ================= READ ACCOUNT =================
    public static ArrayList<TaiKhoan> readAccount() {

        ArrayList<TaiKhoan> list =
                new ArrayList<>();

        try {

            File file =
                    new File(getPath());

            if (!file.exists()) {

                return list;
            }

            BufferedReader br =
                    new BufferedReader(

                            new InputStreamReader(

                                    new FileInputStream(file),

                                    "UTF-8"
                            )
                    );

            String line;

            while ((line = br.readLine()) != null) {

                line = line.trim();

                if (line.isEmpty()) {

                    continue;
                }

                String[] arr =
                        line.split(";");

                String username = arr[0];
                String password = arr[1];
                String role = arr[2];

                String maSV = "";

                if (arr.length >= 4) {

                    maSV = arr[3];
                }

                TaiKhoan tk =
                        new TaiKhoan(

                                username,

                                password,

                                role,

                                maSV
                        );

                list.add(tk);
            }

            br.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }

    // ================= CHECK USERNAME =================
    public static boolean usernameExists(
            String username
    ) {

        for (TaiKhoan tk : readAccount()) {

            if (tk.getUsername()
                    .equalsIgnoreCase(username)) {

                return true;
            }
        }

        return false;
    }

    // ================= GET MA SV ĐÃ GÁN =================
    public static ArrayList<String> getMaSVDaGan() {

        ArrayList<String> ds =
                new ArrayList<>();

        for (TaiKhoan tk : readAccount()) {

            if (tk.getRole()
                    .equalsIgnoreCase("SinhVien")) {

                ds.add(
                        tk.getMaSV()
                );
            }
        }

        return ds;
    }

    // ================= TÌM MA SV CHƯA GÁN =================
    public static String timMaSVChuaGan(
            ArrayList<SinhVien> dsSV
    ) {

        ArrayList<String> daGan =
                getMaSVDaGan();

        for (SinhVien sv : dsSV) {

            if (!daGan.contains(
                    sv.getMaSV()
            )) {

                return sv.getMaSV();
            }
        }

        return null;
    }
}