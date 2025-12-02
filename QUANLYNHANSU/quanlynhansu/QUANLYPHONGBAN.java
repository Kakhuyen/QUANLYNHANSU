package quanlynhansu;

import java.util.ArrayList;
import java.util.List;

public class QUANLYPHONGBAN {

    private final String FILE = "data/phongban.txt";
    private final IREADWRITE rw = new READWRITEDATA();

    public List<PHONGBAN> getAll() {
        List<PHONGBAN> list = new ArrayList<>();

        for (String s : rw.read(FILE)) {
            String[] a = s.split("\\|");
            if (a.length >= 2) {
                list.add(new PHONGBAN(a[0], a[1]));
            }
        }
        return list;
    }
}
