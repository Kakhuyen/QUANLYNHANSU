package quanlynhansu;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class QUANLYNHANVIEN implements IQUANLYNHANVIEN {

    private final String FILE = "data/nhanvien.txt";
    private final IREADWRITE rw = new READWRITEDATA();
    private final List<NHANVIEN> ds = new ArrayList<>();
    public void docFile() {
        ds.clear();
        List<String> list = rw.read(FILE);

        for (String s : list) {
            try {
                String[] a = s.split("\\|");
                if (a.length < 9) continue;

                String ma = a[0];
                String ten = a[1];
                LocalDate ns = LocalDate.parse(a[2]);
                String sdt = a[3];
                String email = a[4];
                String gt = a[5];
                PHONGBAN pb = new PHONGBAN(a[6], "");
                double luong = Double.parseDouble(a[7]);
                String cv = a[8];

                if (cv.equals("Truong phong")) {
                    int soDA = Integer.parseInt(a[9]);
                    ds.add(new TRUONGPHONG(ma, ten, ns, sdt, email, gt, pb, luong,soDA));
                } else {
                    double hs = Double.parseDouble(a[9]);
                    ds.add(new NHANVIENTHUONG(ma, ten, ns, sdt, email, gt, pb, luong, hs));
                }
            } catch (Exception ignored) {}
        }
    }

    public void ghiFile() {
        List<String> list = new ArrayList<>();

        for (NHANVIEN nv : ds) {
            String s = nv.toString();
            list.add(s);
        }

        rw.write(FILE, list);
    }
    @Override
    public void them(NHANVIEN nv) {
        ds.add(nv);
        ghiFile();
    }
    @Override
    public void sua(String maNV) {
        NHANVIEN nv = tim(maNV);
        if (nv == null) {
            System.out.println("Khong tim thay!");
            return;
        }

        nv.setTenNV("Ten moi");
        ghiFile();
    }

    @Override
    public void xoa(String maNV) {
        ds.removeIf(nv -> nv.getMaNV().equalsIgnoreCase(maNV));
        ghiFile();
    }
    @Override
    public NHANVIEN tim(String maNV) {
        for (NHANVIEN nv : ds)
            if (nv.getMaNV().equalsIgnoreCase(maNV))
                return nv;
        return null;
    }

    public List<NHANVIEN> locTheoChucVu(String cv) {
        List<NHANVIEN> kq = new ArrayList<>();
        for (NHANVIEN nv : ds)
            if (nv.getChucVu().equalsIgnoreCase(cv))
                kq.add(nv);
        return kq;
    }

    public List<NHANVIEN> getAll() {
        return ds;
    }
}
