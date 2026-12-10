
package TugasPraktikum9;


public class Soal2 {

    static class BangunDatar {
        protected double alas;
        protected double tinggi;

        BangunDatar(double alas, double tinggi) {
            this.alas = alas;
            this.tinggi = tinggi;
        }

        void info() {
            System.out.println("Alas   : " + this.alas);
            System.out.println("Tinggi : " + this.tinggi);
        }
    }

    static class Segitiga extends BangunDatar {
        Segitiga(double alas, double tinggi) {
            super(alas, tinggi);
        }

        double hitungLuas() {
            return 0.5 * this.alas * this.tinggi;
        }

        @Override
        void info() {
            super.info();
            System.out.println("Luas   : " + hitungLuas());
        }
    }

    public static void jalankan() {
        Segitiga s = new Segitiga(10, 6);
        s.info();
    }
}

