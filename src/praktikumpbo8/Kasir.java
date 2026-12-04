package praktikumpbo8;

public class Kasir {
    double harga;
    int jumlah;
    double diskon;

    // Constructor 1
    Kasir(double harga) {
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
    }

    // Constructor 2
    Kasir(double harga, int jumlah) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
    }

    // Constructor 3
    Kasir(double harga, int jumlah, double diskon) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }

    double hitungTotal() {
        double total = harga * jumlah;
        double potongan = total * diskon / 100;

        return total - potongan;
    }
}