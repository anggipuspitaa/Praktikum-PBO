
package TugasPraktikum7;

import java.util.Scanner;

public class Soal2_KelilingPersegiPanjang {
    static double hitungKeliling(double panjang, double lebar) {
        return 2 * (panjang + lebar);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Panjang : ");
        double p = in.nextDouble();
        System.out.print("Lebar   : ");
        double l = in.nextDouble();
        System.out.println("Keliling = " + hitungKeliling(p, l));
    }
}
