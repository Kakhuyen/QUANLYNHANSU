package quanlynhansu;

import java.util.ArrayList;
import java.util.List;

public class PHONGBAN {

    private String maPhong;
    private String tenPhong;
    private List<NHANVIEN> dsNhanVien;

    public PHONGBAN() {
        dsNhanVien = new ArrayList<>();
    }

    public PHONGBAN(String ma, String ten) {
        this.maPhong = ma;
        this.tenPhong = ten;
        this.dsNhanVien = new ArrayList<>();
    }

    public String getMaPhong() { return maPhong; }
    public String getTenPhong() { return tenPhong; }

    public void setMaPhong(String m) { maPhong = m; }
    public void setTenPhong(String t) { tenPhong = t; }

    public void themNV(NHANVIEN nv) { dsNhanVien.add(nv); }

    @Override
    public String toString() {
        return "Ma phong ban: " + maPhong
                + " | Ten phong ban: " + tenPhong
                + " | So nhan vien: " + dsNhanVien.size();
    }
}
