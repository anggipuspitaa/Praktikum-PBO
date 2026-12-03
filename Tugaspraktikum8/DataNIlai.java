package TugasPraktikum8;

import java.util.Scanner;

public class DataNIlai {
    int[] nilai;
    double rataRata;

    // constructor menerima sejumlah nilai
    DataNIlai(int... nilai) { this.nilai = nilai; }

    // mengembalikan objek yang berisi rata rata
    DataNIlai hitungRataRata() {
        int jumlah = 0;
        for (int n : nilai) jumlah += n;
        DataNIlai hasil = new DataNIlai(nilai);
        hasil.rataRata = (double) jumlah / nilai.length;
        return hasil;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Banyak nilai: ");
        int n = in.nextInt();
        int[] data = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nilai ke-" + (i + 1) + ": ");
            data[i] = in.nextInt();
        }
        DataNIlai hasil = new DataNIlai(data).hitungRataRata();
        System.out.println("Rata-rata = " + hasil.rataRata);
    }
}
