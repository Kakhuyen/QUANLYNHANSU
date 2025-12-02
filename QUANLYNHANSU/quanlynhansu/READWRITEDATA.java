package quanlynhansu;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class READWRITEDATA implements IREADWRITE {

    @Override
    public List<String> read(String fileName) {
        List<String> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) list.add(line);
        } catch (Exception e) {
            System.out.println("Loi doc file: " + e.getMessage());
        }
        return list;
    }

    @Override
    public void write(String fileName, List<String> data) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            for (String s : data) {
                bw.write(s);
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("Loi ghi file: " + e.getMessage());
        }
    }
}
