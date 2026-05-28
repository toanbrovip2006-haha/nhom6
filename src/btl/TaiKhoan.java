package btl;

public class TaiKhoan {

    private String username;
    private String password;

    private String role;
    private String maSV;

    public TaiKhoan() {
    }

    public TaiKhoan(
            String username,
            String password,
            String role,
            String maSV
    ) {

        this.username = username;
        this.password = password;

        this.role = role;
        this.maSV = maSV;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public String getMaSV() {
        return maSV;
    }

    @Override
    public String toString() {

        return username + ";"
                + password + ";"
                + role + ";"
                + maSV;
    }
}       