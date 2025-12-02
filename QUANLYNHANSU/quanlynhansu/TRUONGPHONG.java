package quanlynhansu;

import java.time.LocalDate;
public class TRUONGPHONG  extends NHANVIEN {
    private int soDAPT;

    public TRUONGPHONG() {}

    public TRUONGPHONG(String ma, String ten, LocalDate ns,
    String sdt, String email, String gt,
    PHONGBAN pb, double luongCB, int soDAPT) {
    super(ma, ten, ns, sdt, email, gt, pb, luongCB, "Truong phong");
        this.soDAPT = soDAPT;

    }

    public int getSoDAPT() { return soDAPT; }

    @Override
    public double tinhLuong() {
        return luongCB + soDAPT * 500000;
    }
}
