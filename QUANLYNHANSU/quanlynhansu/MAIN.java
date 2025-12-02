package quanlynhansu;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class MAIN {

    private static final QUANLYNHANVIEN qlNV = new QUANLYNHANVIEN();
    private static final QUANLYPHONGBAN qlPB = new QUANLYPHONGBAN();

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        qlNV.docFile(); 
        System.out.println("=== HE THONG QUAN LY NHAN VIEN ===");

        while (true) {
            menu();
            String c = sc.nextLine().trim();

            switch (c) {
                case "1": themNhanVienThuong(); break;
                case "2": themTruongPhong(); break;
                case "3": suaNV(); break;
                case "4": xoaNV(); break;
                case "5": timNV(); break;
                case "6": locNV(); break;
                case "7": hienTatCa(); break;
                case "8": hienPhongBan(); break;
                case "0":
                    System.out.println("Da thoat.");
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }

    private static void menu() {
        System.out.println("\n===== MENU =====");
        System.out.println("1. Them nhan vien thuong");
        System.out.println("2. Them truong phong");
        System.out.println("3. Sua nhan vien");
        System.out.println("4. Xoa nhan vien");
        System.out.println("5. Tim nhan vien");
        System.out.println("6. Loc theo chuc vu");
        System.out.println("7. Hien thi tat ca");
        System.out.println("8. Hien thi danh sach phong ban");
        System.out.println("0. Thoat");
        System.out.print("Chon: ");
    }
    private static String nhapMaNV() {
        while (true) {
            System.out.print("Nhap ma NV (VD: NV001): ");
            String ma = sc.nextLine().trim();
            if (!ma.matches("^NV\\d{3}$")) {
                System.out.println("Sai dinh dang! (NVxxx)");
                continue;
            }
            if (qlNV.tim(ma) != null) {
                System.out.println("Ma nhan vien da ton tai!");
                continue;
            }
            return ma;
        }
    }

    private static String nhapTen() {
        while (true) {
            System.out.print("Nhap ten: ");
            String ten = sc.nextLine().trim();
            if (!ten.isEmpty()) return ten;
            System.out.println("Ten khong duoc rong!");
        }
    }

    private static String nhapGioiTinh() {
        while (true) {
            System.out.print("Nhap gioi tinh (Nam/Nu): ");
            String gt = sc.nextLine().trim();
            if (gt.equalsIgnoreCase("Nam") || gt.equalsIgnoreCase("Nu"))
                return gt;
            System.out.println("Chi duoc nhap Nam hoac Nu!");
        }
    }

    private static LocalDate nhapNgaySinh() {
        while (true) {
            try {
                System.out.print("Nhap ngay sinh (yyyy-MM-dd): ");
                LocalDate d = LocalDate.parse(sc.nextLine().trim());
                int age = LocalDate.now().getYear() - d.getYear();
                if (age < 18 || age > 60) {
                    System.out.println("Tuoi phai tu 18 den 60!");
                    continue;
                }
                return d;
            } catch (DateTimeParseException e) {
                System.out.println("Sai dinh dang ngay!");
            }
        }
    }

    private static String nhapSDT() {
        while (true) {
            System.out.print("Nhap SDT (10 so): ");
            String s = sc.nextLine().trim();
            if (s.matches("^0\\d{9}$")) return s;
            System.out.println("SDT khong hop le!");
        }
    }

    private static String nhapEmail() {
        while (true) {
            System.out.print("Nhap Email: ");
            String s = sc.nextLine().trim();
            if (s.matches("^[A-Za-z0-9+_.-]+@(.+)$")) return s;
            System.out.println("Email khong hop le!");
        }
    }

    private static PHONGBAN nhapPhongBan() {
        List<PHONGBAN> list = qlPB.getAll();
        while (true) {
            System.out.print("Nhap ma phong (VD PB01): ");
            String ma = sc.nextLine().trim();
            for (PHONGBAN pb : list) {
                if (pb.getMaPhong().equalsIgnoreCase(ma))
                    return pb;
            }
            System.out.println("Ma phong khong ton tai!");
        }
    }

    private static double nhapLuong() {
        while (true) {
            System.out.print("Nhap luong co ban (>0): ");
            try {
                double l = Double.parseDouble(sc.nextLine().trim());
                if (l > 0) return l;
            } catch (Exception ignored) {}
            System.out.println("Luong khong hop le!");
        }
    }
    private static void themNhanVienThuong() {
        System.out.println("\n=== Them Nhan Vien Thuong ===");

        String ma = nhapMaNV();
        String ten = nhapTen();
        String gt = nhapGioiTinh();
        LocalDate ns = nhapNgaySinh();
        String sdt = nhapSDT();
        String email = nhapEmail();
        PHONGBAN pb = nhapPhongBan();
        double luong = nhapLuong();

        double heSo;
        while (true) {
            System.out.print("Nhap he so nang suat (>0): ");
            try {
                heSo = Double.parseDouble(sc.nextLine().trim());
                if (heSo > 0) break;
            } catch (Exception ignored) {}
            System.out.println("He so khong hop le!");
        }

        NHANVIENTHUONG nv = new NHANVIENTHUONG(ma, ten, ns, sdt, email, gt, pb, luong, heSo);
        qlNV.them(nv);

        System.out.println("Da them nhan vien thuong!");
    }

    private static void themTruongPhong() {
        System.out.println("\n=== Them Truong Phong ===");

        String ma = nhapMaNV();
        String ten = nhapTen();
        String gt = nhapGioiTinh();
        LocalDate ns = nhapNgaySinh();
        String sdt = nhapSDT();
        String email = nhapEmail();
        PHONGBAN pb = nhapPhongBan();
        double luong = nhapLuong();

        int soDAPT;
        while (true) {
            System.out.print("Nhap so du an phu trach: ");
            try {
                soDAPT = Integer.parseInt(sc.nextLine().trim());
                if (soDAPT >= 0) break;
            } catch (Exception ignored) {}
            System.out.println("Nhap so nguyen >= 0!");
        }

        TRUONGPHONG nv = new TRUONGPHONG(ma, ten, ns, sdt, email, gt, pb, luong, soDAPT);
        qlNV.them(nv);

        System.out.println("Da them truong phong!");
    }

    private static void suaNV() {
        System.out.print("Nhap ma NV can sua: ");
        String ma = sc.nextLine().trim();

        NHANVIEN nv = qlNV.tim(ma);
        if (nv == null) {
            System.out.println("Khong tim thay!");
            return;
        }

        System.out.print("Nhap ten moi (de trong neu bo qua): ");
        String ten = sc.nextLine().trim();
        if (!ten.isEmpty()) nv.setTenNV(ten);

        System.out.print("Nhap SDT moi: ");
        String sdt = sc.nextLine().trim();
        if (sdt.matches("^0\\d{9}$")) nv.setSoDT(sdt);

        System.out.print("Nhap Email moi: ");
        String email = sc.nextLine().trim();
        if (email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) nv.setEmail(email);

        System.out.print("Nhap luong moi: ");
        try {
            double l = Double.parseDouble(sc.nextLine().trim());
            if (l > 0) nv.setLuongCB(l);
        } catch (Exception ignored) {}

        qlNV.ghiFile();
        System.out.println("Da cap nhat!");
    }

    private static void xoaNV() {
        System.out.print("Nhap ma NV can xoa: ");
        String ma = sc.nextLine().trim();
        qlNV.xoa(ma);
        System.out.println("Da xoa (neu co)!");
    }

    private static void timNV() {
        System.out.print("Nhap ma NV: ");
        String ma = sc.nextLine().trim();
        NHANVIEN nv = qlNV.tim(ma);
        System.out.println(nv != null ? nv : "Khong tim thay!");
    }

    private static void locNV() {
        System.out.print("Nhap chuc vu can loc: ");
        String cv = sc.nextLine().trim();
        List<NHANVIEN> list = qlNV.locTheoChucVu(cv);
        if (list.isEmpty()) System.out.println("Khong tim thay!");
        else list.forEach(System.out::println);
    }

    private static void hienTatCa() {
        List<NHANVIEN> list = qlNV.getAll();
        if (list.isEmpty()) System.out.println("Danh sach rong!");
        else list.forEach(System.out::println);
    }

    private static void hienPhongBan() {
        List<PHONGBAN> list = qlPB.getAll();
        list.forEach(System.out::println);
    }
}
