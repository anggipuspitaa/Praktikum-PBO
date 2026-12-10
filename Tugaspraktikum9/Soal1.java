
package TugasPraktikum9;

public class Soal1 {

    static class Hewan {
        protected String kaki;
        protected String contoh;

        Hewan(String kaki, String contoh) {
            this.kaki = kaki;
            this.contoh = contoh;
        }

        void tampilMacam() {
            System.out.println("- hewan berkaki " + this.kaki);
        }

        void tampilContoh() {
            System.out.println("- hewan berkaki " + this.kaki + ": " + this.contoh);
        }
    }

    static class HewanKakiDua extends Hewan {
        HewanKakiDua() { super("dua", "kangguru, ayam, bebek, dll"); }
    }

    static class HewanKakiEnam extends Hewan {
        HewanKakiEnam() { super("enam", "capung, nyamuk, kupu-kupu, dll"); }
    }

    static class HewanKakiEmpat extends Hewan {
        HewanKakiEmpat() { super("empat", "kucing, anjing, kuda, dll"); }
    }

    static class HewanKakiDelapan extends Hewan {
        HewanKakiDelapan() { super("delapan", "kepiting, belalang, laba-laba, dll"); }
    }

    public static void jalankan() {
        Hewan h1 = new HewanKakiDua();
        Hewan h2 = new HewanKakiEnam();
        Hewan h3 = new HewanKakiEmpat();
        Hewan h4 = new HewanKakiDelapan();

        System.out.println("Macam-macam hewan:");
        h1.tampilMacam();
        h2.tampilMacam();
        h3.tampilMacam();
        h4.tampilMacam();

        System.out.println("Contoh hewan:");
        h1.tampilContoh();
        h2.tampilContoh();
        h3.tampilContoh();
        h4.tampilContoh();
    }
}