package praktikumpbo8;

public class Nilai {
    double nilai1;
    double nilai2;
    double nilai3;

    Nilai(double nilai1, double nilai2, double nilai3) {
        this.nilai1 = nilai1;
        this.nilai2 = nilai2;
        this.nilai3 = nilai3;
    }

    HasilRataRata hitungRataRata() {

        double rataRata = (nilai1 + nilai2 + nilai3) / 3;

        return new HasilRataRata(rataRata);
    }
}
