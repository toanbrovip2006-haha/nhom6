package btl;

import java.util.ArrayList;

public interface StudentInterface {

    void themSinhVien(SinhVien sv);

    void suaSinhVien(int index, SinhVien sv);

    void xoaSinhVien(int index);

    ArrayList<SinhVien> getDanhSach();

    void saveFile();
}