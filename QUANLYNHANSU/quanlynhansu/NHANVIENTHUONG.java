package quanlynhansu;

import java.time.LocalDate;

public class NHANVIENTHUONG extends NHANVIEN {

    private double heSoNS;

    public NHANVIENTHUONG() {}

    public NHANVIENTHUONG(String ma, String ten, LocalDate ns,
                          String sdt, String email, String gt,
                          PHONGBAN pb, double luongCB, double heSoNS) {

        super(ma, ten, ns, sdt, email, gt, pb, luongCB, "Nhan vien thuong");
        this.heSoNS = heSoNS;
    }

    public double getHeSoNS() { return heSoNS; }

    @Override
    public double tinhLuong() {
        return luongCB * heSoNS;
    }
}
