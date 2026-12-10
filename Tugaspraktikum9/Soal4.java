package TugasPraktikum9;

public class Soal4 {

    static class Hewan {
        public String nama;

        Hewan(String nama) {
            this.nama = nama;
        }

        void makan() {
            System.out.println(this.nama + " sedang makan");
        }
    }

    static class Kucing extends Hewan {
        Kucing(String nama) {
            super(nama);
        }

        String display() {
            return this.nama;
        }
    }

    public static void jalankan() {
        Kucing kucing = new Kucing("Tom");
        kucing.makan();
        System.out.println("Nama hewan : " + kucing.display());
    }
}