-package quanlynhansu;

import java.util.List;

public interface IREADWRITE {
    List<String> read(String fileName);
    void write(String fileName, List<String> data);
}
