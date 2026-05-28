package btl;

public class SinhVien {

    private String maSV;
    private String hoTen;

    private double diemJava;
    private double diemWeb;
    private double diemHTML;

    public SinhVien() {
    }

    public SinhVien(
            String maSV,
            String hoTen,
            double diemJava,
            double diemWeb,
            double diemHTML
    ) {

        this.maSV = maSV;
        this.hoTen = hoTen;

        this.diemJava = diemJava;
        this.diemWeb = diemWeb;
        this.diemHTML = diemHTML;
    }

    public String getMaSV() {
        return maSV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public double getDiemJava() {
        return diemJava;
    }

    public double getDiemWeb() {
        return diemWeb;
    }

    public double getDiemHTML() {
        return diemHTML;
    }

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public void setDiemJava(double diemJava) {
        this.diemJava = diemJava;
    }

    public void setDiemWeb(double diemWeb) {
        this.diemWeb = diemWeb;
    }

    public void setDiemHTML(double diemHTML) {
        this.diemHTML = diemHTML;
    }

    public double tinhTB() {

        return Math.round(
                ((diemJava + diemWeb + diemHTML) / 3.0)
                        * 10.0
        ) / 10.0;
    }

    public String xepLoai() {

        double tb = tinhTB();

        if (tb >= 8) {
            return "Giỏi";
        }

        if (tb >= 6.5) {
            return "Khá";
        }

        if (tb >= 5) {
            return "Trung bình";
        }

        return "Yếu";
    }

    @Override
    public String toString() {

        return maSV + ";"
                + hoTen + ";"
                + diemJava + ";"
                + diemWeb + ";"
                + diemHTML;
    }
}