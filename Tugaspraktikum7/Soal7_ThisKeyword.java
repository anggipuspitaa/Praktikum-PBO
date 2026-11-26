
package TugasPraktikum7;

import java.util.Scanner;

class DataMhs {
    private String nama, npm, kelas;

    DataMhs(String nama, String npm, String kelas) {
        this.nama = nama;    // this membedakan atribut dengan parameter
        this.npm = npm;
        this.kelas = kelas;
    }

    void tampil() {
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }
}

public class Soal7_ThisKeyword {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Nama  : ");
        String nama = in.nextLine();
        System.out.print("NPM   : ");
        String npm = in.nextLine();
        System.out.print("Kelas : ");
        String kelas = in.nextLine();

        DataMhs d = new DataMhs(nama, npm, kelas);
        System.out.println("\n=== Data Mahasiswa ===");
        d.tampil();
    }
}
