
package TugasPraktikum7;

public class Soal4_SumpahPemuda {
    private String kalimatPertama;

    // Kalimat pertama ada di dalam konstruktor
    public Soal4_SumpahPemuda() {
        kalimatPertama = "Kami putra dan putri Indonesia";
        System.out.println("SUMPAH PEMUDA");
        System.out.println(kalimatPertama);
    }

    // Tiga kalimat lanjutan ditampilkan lewat method
    public void tampilkanSumpah() {
        System.out.println("1. Mengaku bertumpah darah yang satu, tanah air Indonesia.");
        System.out.println("2. Mengaku berbangsa yang satu, bangsa Indonesia.");
        System.out.println("3. Menjunjung bahasa persatuan, bahasa Indonesia.");
    }

    public static void main(String[] args) {
        Soal4_SumpahPemuda s = new Soal4_SumpahPemuda();
        s.tampilkanSumpah();
    }
}