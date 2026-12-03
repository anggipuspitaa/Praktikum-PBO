package TugasPraktikum8;

import java.util.Scanner;

public class Biner{
    String konversi(int n) {
        if (n == 0) return "0";
        String biner = "";
        while (n > 0) {
            biner = (n % 2) + biner;
            n /= 2;
        }
        return biner;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat: ");
        int n = in.nextInt();
        System.out.println("Biner: " + new Biner().konversi(n));
    }
}
