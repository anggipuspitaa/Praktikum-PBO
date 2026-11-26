
package TugasPraktikum7;

public class Soal5_Rekursif {
    // Contoh rekursif: faktorial
    static long faktorial(int n) {
        if (n <= 1) return 1;          // kasus dasar
        return n * faktorial(n - 1);   // method memanggil dirinya sendiri
    }

    public static void main(String[] args) {
        for (int i = 0; i <= 10; i++) {
            System.out.println(i + "! = " + faktorial(i));
        }
    }
}
