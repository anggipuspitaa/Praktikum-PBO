
package TugasPraktikum7;
// Soal 1: Contoh kelas menjadi objek
class Mobil {
    String merk;
    String warna;

    void info() {
        System.out.println("Mobil " + merk + " berwarna " + warna);
    }
}
public class Soal1_Mobil {
    public static void main(String[] args) {
        Mobil m1 = new Mobil();   // kelas -> objek (instansiasi)
        m1.merk = "Toyota";
        m1.warna = "Merah";
        m1.info();

        Mobil m2 = new Mobil();   // objek kedua dari kelas yang sama
        m2.merk = "Honda";
        m2.warna = "Hitam";
        m2.info();
    }
}
