package praktikumpbo8;

import java.util.Scanner;

public class Faktorial {
        public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int angka;
        long hasil = 1;

        System.out.print("Masukkan angka: ");
        angka = input.nextInt();

        if (angka < 0) {
            System.out.println("Angka tidak boleh negatif!");
        } else {
            for (int i = 1; i <= angka; i++) {
                hasil = hasil * i;
            }

            System.out.println("Faktorial dari " + angka + " adalah: " + hasil);
        }
    }
}
