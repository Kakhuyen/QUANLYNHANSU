package quanlynhansu;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.util.Locale;
public abstract class NHANVIEN {
    protected String maNV;
    protected String tenNV;
    protected LocalDate ngaySinh;
    protected String soDT;
    protected String email;
    protected String gioiTinh;
    protected PHONGBAN phong;
    protected double luongCB;
    protected String chucVu;

    public NHANVIEN() {}

    public NHANVIEN(String maNV, String tenNV, LocalDate ngaySinh,
                    String soDT, String email, String gioiTinh,
                    PHONGBAN phong, double luongCB, String chucVu) {

        this.maNV = maNV;
        this.tenNV = tenNV;
        this.ngaySinh = ngaySinh;
        this.soDT = soDT;
        this.email = email;
        this.gioiTinh = gioiTinh;
        this.phong = phong;
        this.luongCB = luongCB;
        this.chucVu = chucVu;
    }
    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getTenNV() {
        return tenNV;
    }

    public void setTenNV(String tenNV) {
        this.tenNV = tenNV;
    }

    public LocalDate getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(LocalDate ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getSoDT() {
        return soDT;
    }

    public void setSoDT(String soDT) {
        this.soDT = soDT;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public PHONGBAN getPhong() {
        return phong;
    }

    public void setPhong(PHONGBAN phong) {
        this.phong = phong;
    }

    public double getLuongCB() {
        return luongCB;
    }

    public void setLuongCB(double luongCB) {
        this.luongCB = luongCB;
    }

    public String getChucVu() {
        return chucVu;
    }

    public void setChucVu(String chucVu) {
        this.chucVu = chucVu;
    }
     private String dinhDangTien(double money) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("vi", "VN"));
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        DecimalFormat df = new DecimalFormat("#,###", symbols);
        return df.format(money) + " ₫";
    }
    public abstract double tinhLuong();
    @Override
    public String toString() {
        return maNV + "|" + tenNV + "|" + ngaySinh +
                "|" + soDT + "|" + email + "|" + gioiTinh +
                "|" + phong.getMaPhong() +
                "|" + luongCB + "|" + chucVu +
                "|Luong:" + dinhDangTien(tinhLuong());
    }
}
