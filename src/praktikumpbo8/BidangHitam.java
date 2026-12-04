package praktikumpbo8;

public class BidangHitam {
        int hitungLuasHitam(PersegiPanjang luar, PersegiPanjang dalam) {

        int luasLuar = luar.hitungLuas();
        int luasDalam = dalam.hitungLuas();

        return luasLuar - luasDalam;
    }
}
