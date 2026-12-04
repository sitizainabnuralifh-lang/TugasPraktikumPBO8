package praktikumpbo8;

import java.util.Scanner;

public class Biner {
    int angka;

    Biner(int angka) {
        this.angka = angka;
    }

    String konversi() {
        if (angka == 0) {
            return "0";
        }

        String hasil = "";
        int nilai = angka;

        while (nilai > 0) {
            int sisa = nilai % 2;
            hasil = sisa + hasil;
            nilai = nilai / 2;
        }

        return hasil;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan bulat: ");
        int angka = input.nextInt();

        if (angka < 0) {
            System.out.println("Masukkan bilangan positif!");
        } else {
            Biner objek = new Biner(angka);

            System.out.println("Bilangan biner: " + objek.konversi());
        }
    }
}