package cr424ag.nguyenvuonganhtuan.apptodolist;

import java.io.Serializable;

public class KhachHang implements Serializable {
private int id;
    private String TenDangNhap,SDT, Password;

    public KhachHang(String tenDangNhap, String SDT, String password) {
        TenDangNhap = tenDangNhap;
        this.SDT = SDT;
        Password = password;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTenDangNhap() {
        return TenDangNhap;
    }

    public void setTenDangNhap(String tenDangNhap) {
        TenDangNhap = tenDangNhap;
    }

    public String getSDT() {
        return SDT;
    }

    public void setSDT(String SDT) {
        this.SDT = SDT;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }

    public KhachHang() {
    }

    public KhachHang(String tenDangNhap, String password) {
        TenDangNhap = tenDangNhap;
        Password = password;
    }
}
