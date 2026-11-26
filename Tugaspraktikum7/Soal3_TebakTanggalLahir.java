
package TugasPraktikum7;

import java.util.Scanner;

public class Soal3_TebakTanggalLahir {
    // Method berparameter: bulan dan tanggal digabung menjadi satu angka
    // Contoh: Januari (1) tanggal 14 -> 1*100 + 14 = 114
    static int hitung(int bulan, int tanggal) {
        return bulan * 100 + tanggal;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Bulan lahir (1-12) : ");
        int bulan = in.nextInt();
        System.out.print("Tanggal lahir      : ");
        int tanggal = in.nextInt();
        System.out.println("Hasil akhir = " + hitung(bulan, tanggal));
    }
}
