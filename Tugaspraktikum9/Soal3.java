
package TugasPraktikum9;


public class Soal3 {

    static class Kubus {
        private double sisi;

        Kubus(double sisi) {
            this.sisi = sisi;
        }

        public void setSisi(double sisi) {
            this.sisi = sisi;
        }

        public double getSisi() {
            return this.sisi;
        }

        public double hitungVolume() {
            return this.sisi * this.sisi * this.sisi;
        }
    }

    public static void jalankan() {
        Kubus k = new Kubus(5);
        System.out.println("Sisi   : " + k.getSisi());
        System.out.println("Volume : " + k.hitungVolume());

        k.setSisi(10);
        System.out.println("Sisi baru   : " + k.getSisi());
        System.out.println("Volume baru : " + k.hitungVolume());
    }
}