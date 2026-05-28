package btl;

import java.io.*;
import java.util.ArrayList;

public class FileUtil {

    private static String getPath() {

        return System.getProperty("user.dir")
                + File.separator
                + "data.txt";
    }

    // ================= WRITE =================
    public static void writeFile(
            ArrayList<SinhVien> ds) {

        try {

            BufferedWriter bw =
                    new BufferedWriter(

                            new OutputStreamWriter(

                                    new FileOutputStream(
                                            getPath()
                                    ),

                                    "UTF-8"
                            )
                    );

            for (SinhVien sv : ds) {

                bw.write(sv.toString());

                bw.newLine();
            }

            bw.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // ================= READ =================
    public static ArrayList<SinhVien> readFile() {

        ArrayList<SinhVien> ds =
                new ArrayList<>();

        try {

            File file =
                    new File(getPath());

            if (!file.exists()) {

                return ds;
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

                String[] arr =
                        line.split(";");

                SinhVien sv =
                        new SinhVien(

                                arr[0],

                                arr[1],

                                Double.parseDouble(arr[2]),

                                Double.parseDouble(arr[3]),

                                Double.parseDouble(arr[4])
                        );

                ds.add(sv);
            }

            br.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return ds;
    }
}