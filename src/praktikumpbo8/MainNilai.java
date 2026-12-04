package praktikumpbo8;

import java.util.Scanner;

public class MainNilai {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai pertama: ");
        double n1 = input.nextDouble();

        System.out.print("Masukkan nilai kedua: ");
        double n2 = input.nextDouble();

        System.out.print("Masukkan nilai ketiga: ");
        double n3 = input.nextDouble();

        Nilai objek = new Nilai(n1, n2, n3);

        HasilRataRata hasil = objek.hitungRataRata();

        hasil.tampilkan();
    }
}