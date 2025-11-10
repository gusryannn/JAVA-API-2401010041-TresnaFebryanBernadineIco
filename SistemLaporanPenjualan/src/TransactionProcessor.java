import java.util.List;

public class TransactionProcessor {
    public double hitungTotalKeseluruhan(List<Penjualan> daftarPenjualan) {
        double total = 0;
        for (Penjualan p : daftarPenjualan) {
            total += p.getTotal();
        }
        return total;
    }
}
