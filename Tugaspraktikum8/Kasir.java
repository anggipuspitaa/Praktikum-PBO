package TugasPraktikum8;

import java.util.Scanner;

public class Kasir{
    double harga, diskon;   // diskon dalam persen
    int jumlah;
    double total;

    // Hanya harga barang
    Kasir(double harga) {
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
        hitung();
    }
    // Harga dan jumlah barang
    Kasir(double harga, int jumlah) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
        hitung();
    }
    // Data lengkap
    Kasir(double harga, int jumlah, double diskon) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
        hitung();
    }
    void hitung() {
        double subtotal = harga * jumlah;
        total = subtotal - (subtotal * diskon / 100);
    }
    public static void main(String[] args) {
        Kasir k1 = new Kasir(10000);
        Kasir k2 = new Kasir(10000, 3);
        Kasir k3 = new Kasir(10000, 3, 10);
        System.out.println("Harga saja            : " + k1.total);
        System.out.println("Harga + jumlah        : " + k2.total);
        System.out.println("Harga + jumlah + diskon: " + k3.total);
    }
}
