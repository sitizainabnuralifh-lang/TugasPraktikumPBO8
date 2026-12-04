package praktikumpbo8;

public class Pangkat {
    int angka;
    int pangkat;

    Pangkat(int angka, int pangkat) {
        this.angka = angka;
        this.pangkat = pangkat;
    }

    int hitungPangkat() {
        int hasil = 1;

        for (int i = 1; i <= pangkat; i++) {
            hasil = hasil * angka;
        }

        return hasil;
    }
}
