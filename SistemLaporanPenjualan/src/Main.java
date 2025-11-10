import java.util.List;

public class Main {
    public static void main(String[] args) {
        String inputFile = "sales.txt";
        String outputFile = "laporan_penjualan.txt";

        // 1. Baca data dari file
        SalesReader reader = new SalesReader();
        List<Penjualan> dataPenjualan = reader.readSales(inputFile);

        // 2. Proses transaksi
        TransactionProcessor processor = new TransactionProcessor();
        double totalKeseluruhan = processor.hitungTotalKeseluruhan(dataPenjualan);

        // 3. Buat laporan hasil
        SalesReport report = new SalesReport();
        report.buatLaporan(outputFile, dataPenjualan, totalKeseluruhan);

        System.out.println("✅ Laporan berhasil dibuat di file: " + outputFile);
    }
}
