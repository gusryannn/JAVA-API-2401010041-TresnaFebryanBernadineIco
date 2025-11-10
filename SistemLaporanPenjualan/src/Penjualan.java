public class Penjualan {
    private String namaProduk;
    private int jumlah;
    private double harga;

    public Penjualan(String namaProduk, int jumlah, double harga) {
        this.namaProduk = namaProduk;
        this.jumlah = jumlah;
        this.harga = harga;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double getHarga() {
        return harga;
    }

    public double getTotal() {
        return jumlah * harga;
    }
}
