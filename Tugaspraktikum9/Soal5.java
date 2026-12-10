
package TugasPraktikum9;

public class Soal5 {

    static class Produk {
        protected String judul;
        protected String penulis;

        Produk(String judul, String penulis) {
            this.judul = judul;
            this.penulis = penulis;
        }
    }

    static class Komik extends Produk {
        Komik(String judul, String penulis) {
            super(judul, penulis);
        }

        void getInfoProduk() {
            System.out.println("Judul   : " + this.judul);
            System.out.println("Penulis : " + this.penulis);
        }
    }

    static class Games extends Produk {
        Games(String judul, String penulis) {
            super(judul, penulis);
        }

        void getInfoProduk() {
            System.out.println("Judul   : " + this.judul);
            System.out.println("Penulis : " + this.penulis);
        }
    }

    public static void jalankan() {
        Komik komik = new Komik("Naruto", "Masashi Kishimoto");
        Games games = new Games("Minecraft", "Markus Persson");

        System.out.println("--- Info Komik ---");
        komik.getInfoProduk();
        System.out.println("--- Info Games ---");
        games.getInfoProduk();
    }
}
