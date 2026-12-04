package praktikumpbo8;

import java.util.Scanner;

public class MainPangkat {
        public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        int angka = input.nextInt();

        System.out.print("Masukkan pangkat: ");
        int pangkat = input.nextInt();

        Pangkat objek = new Pangkat(angka, pangkat);

        System.out.println("Hasil: " + objek.hitungPangkat());
    }
}
