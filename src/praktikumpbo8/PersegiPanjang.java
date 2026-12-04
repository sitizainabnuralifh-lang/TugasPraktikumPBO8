package praktikumpbo8;

public class PersegiPanjang {
    int panjang;
    int lebar;

    PersegiPanjang(int panjang, int lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    int hitungLuas() {
        return panjang * lebar;
    }
}
