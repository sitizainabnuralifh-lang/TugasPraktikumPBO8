package praktikumpbo8;

public class BarisAngka {
    void tampilkanAngka(int[] angka) {

        for (int i = 0; i < angka.length; i++) {

            angka[i] = 6 * (int) Math.pow(2, i);

            System.out.print(angka[i] + " ");
        }
    }

    public static void main(String[] args) {

        int[] data = new int[5];

        BarisAngka objek = new BarisAngka();

        System.out.println("Barisan Angka:");

        objek.tampilkanAngka(data);
    }
}    
