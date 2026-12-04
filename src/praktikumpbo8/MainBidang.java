package praktikumpbo8;

public class MainBidang {
        public static void main(String[] args) {

        PersegiPanjang luar = new PersegiPanjang(10, 5);

        PersegiPanjang dalam = new PersegiPanjang(8, 4);

        BidangHitam objek = new BidangHitam();

        int hasil = objek.hitungLuasHitam(luar, dalam);

        System.out.println("Luas Persegi Panjang Luar: "
                + luar.hitungLuas());

        System.out.println("Luas Persegi Panjang Dalam: "
                + dalam.hitungLuas());

        System.out.println("Luas Bidang Hitam: " + hasil);
    }
}