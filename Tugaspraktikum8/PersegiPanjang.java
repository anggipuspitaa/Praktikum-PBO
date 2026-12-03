package TugasPraktikum8;

public class PersegiPanjang{
    double panjang, lebar;
    PersegiPanjang(double p, double l) { panjang = p; lebar = l; }
    double luas() { return panjang * lebar; }

    // objek sebagai parameter
    double selisihLuas(PersegiPanjang dalam) {
        return this.luas() - dalam.luas();
    }
    public static void main(String[] args) {
        PersegiPanjang luar  = new PersegiPanjang(10, 5);
        PersegiPanjang putih = new PersegiPanjang(8, 4);
        System.out.println("Luas bidang hitam = " + luar.selisihLuas(putih)); // 18.0
    }
}
