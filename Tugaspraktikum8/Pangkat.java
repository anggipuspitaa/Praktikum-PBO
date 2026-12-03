package TugasPraktikum8;

import java.util.Scanner;

public class Pangkat{
    double hitung(double basis, int pangkat) {
        double hasil = 1;
        for (int i = 0; i < Math.abs(pangkat); i++) hasil *= basis;
        return pangkat >= 0 ? hasil : 1 / hasil;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Basis: ");
        double b = in.nextDouble();
        System.out.print("Pangkat: ");
        int p = in.nextInt();
        System.out.println(b + " ^ " + p + " = " + new Pangkat().hitung(b, p));
    }
}
