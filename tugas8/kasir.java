package tugas8;

public class kasir {
    private double harga;
    private int jumlah;
    private double diskon; // dalam persen

    // Constructor 1: hanya harga barang
    public kasir(double harga) {
        this.harga = harga;
        this.jumlah = 1;     // default 1
        this.diskon = 0;     // tidak ada diskon
    }

    // Constructor 2: harga + jumlah barang
    public kasir(double harga, int jumlah) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;     // tidak ada diskon
    }

    // Constructor 3: harga + jumlah + diskon
    public kasir(double harga, int jumlah, double diskon) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }

    // Method menghitung total harga
    public double hitungTotal() {
        double total = harga * jumlah;
        double potongan = total * (diskon / 100);
        return total - potongan;
    }
}
