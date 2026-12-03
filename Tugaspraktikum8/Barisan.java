package TugasPraktikum8;

public class Barisan{
    int[] angka = new int[5];

    static void isiBarisan(Barisan b) {   // b = referensi ke objek asli
        b.angka[0] = 6;
        for (int i = 1; i < b.angka.length; i++)
            b.angka[i] = b.angka[i - 1] * 2;
    }
    public static void main(String[] args) {
        Barisan b = new Barisan();
        isiBarisan(b);                    // objek diubah lewat referensi
        System.out.print("{");
        for (int i = 0; i < b.angka.length; i++)
            System.out.print(b.angka[i] + (i < b.angka.length - 1 ? ", " : ""));
        System.out.println("}");          // {6, 12, 24, 48, 96}
    }
}
