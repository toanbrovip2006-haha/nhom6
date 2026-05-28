package btl;

import java.util.ArrayList;

public class StudentService implements StudentInterface {

    private ArrayList<SinhVien> ds;

    public StudentService() {

        ds = FileUtil.readFile();
    }

    @Override
    public void themSinhVien(SinhVien sv) {

        ds.add(sv);
    }

    @Override
    public void suaSinhVien(int index, SinhVien sv) {

        ds.set(index, sv);
    }

    @Override
    public void xoaSinhVien(int index) {

        ds.remove(index);
    }

    @Override
    public ArrayList<SinhVien> getDanhSach() {

        return ds;
    }

    @Override
    public void saveFile() {

        FileUtil.writeFile(ds);
    }
}