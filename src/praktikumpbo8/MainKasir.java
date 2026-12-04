package praktikumpbo8;

 import java.util.Scanner;

public class MainKasir {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan harga barang: ");
        double harga = input.nextDouble();

        System.out.print("Masukkan jumlah barang: ");
        int jumlah = input.nextInt();

        System.out.print("Masukkan diskon (%): ");
        double diskon = input.nextDouble();

        Kasir objek = new Kasir(harga, jumlah, diskon);

        System.out.println("----------------------");
        System.out.println("Harga Barang : " + harga);
        System.out.println("Jumlah Barang: " + jumlah);
        System.out.println("Diskon       : " + diskon + "%");
        System.out.println("Total Harga  : " + objek.hitungTotal());
    }
}
