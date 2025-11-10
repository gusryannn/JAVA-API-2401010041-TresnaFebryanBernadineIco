
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class SalesReader {
    public List<Penjualan> readSales(String fileName) {
        List<Penjualan> daftarPenjualan = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 3) {
                    String nama = data[0].trim();
                    int jumlah = Integer.parseInt(data[1].trim());
                    double harga = Double.parseDouble(data[2].trim());
                    daftarPenjualan.add(new Penjualan(nama, jumlah, harga));
                }
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca file: " + e.getMessage());
        }

        return daftarPenjualan;
    }
}
