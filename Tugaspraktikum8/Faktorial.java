package TugasPraktikum8;

import java.util.Scanner;

public class Faktorial{
    long hitung(int n) {
        long hasil = 1;
        for (int i = 2; i <= n; i++) hasil *= i;
        return hasil;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan n: ");
        int n = in.nextInt();
        System.out.println(n + "! = " + new Faktorial().hitung(n));
    }
}

