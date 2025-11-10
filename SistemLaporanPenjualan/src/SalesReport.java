import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class SalesReport {
    public void buatLaporan(String fileName, List<Penjualan> daftarPenjualan, double totalKeseluruhan) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write("=== LAPORAN PENJUALAN ===\n");
            writer.write("Waktu Laporan: " +
                    LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")) + "\n\n");

            for (Penjualan p : daftarPenjualan) {
                writer.write(String.format("%s | Jumlah: %d | Harga: Rp%.0f | Total: Rp%.0f\n",
                        p.getNamaProduk(), p.getJumlah(), p.getHarga(), p.getTotal()));
            }

            writer.write("\n----------------------------------\n");
            writer.write(String.format("Total Penjualan Keseluruhan: Rp%.0f\n", totalKeseluruhan));
            writer.write("==================================\n");

        } catch (IOException e) {
            System.out.println("Gagal menulis laporan: " + e.getMessage());
        }
    }
}
