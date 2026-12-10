
package TugasPraktikum9;

public class Soal6 {

    static class Produk {
        protected String judul;
        protected String penulis;

        Produk(String judul, String penulis) {
            this.judul = judul;
            this.penulis = penulis;
        }
    }

    static class Komik extends Produk {
        int jumlahHalaman;

        Komik(int jumlahHalaman, String judul, String penulis) {
            super(judul, penulis);
            this.jumlahHalaman = jumlahHalaman;
        }

        void getInfoProduk() {
            System.out.println("Judul          : " + this.judul);
            System.out.println("Penulis        : " + this.penulis);
            System.out.println("Jumlah Halaman : " + this.jumlahHalaman);
        }
    }

    static class Games extends Produk {
        int waktuMain;   // dalam jam

        Games(int waktuMain, String judul, String penulis) {
            super(judul, penulis);
            this.waktuMain = waktuMain;
        }

        void getInfoProduk() {
            System.out.println("Judul      : " + this.judul);
            System.out.println("Penulis    : " + this.penulis);
            System.out.println("Waktu Main : " + this.waktuMain + " jam");
        }
    }

    public static void jalankan() {
        Komik komik = new Komik(200, "Naruto", "Masashi Kishimoto");
        Games games = new Games(50, "Minecraft", "Markus Persson");

        System.out.println("--- Info Komik ---");
        komik.getInfoProduk();
        System.out.println("--- Info Games ---");
        games.getInfoProduk();
    }
}
