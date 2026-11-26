
package TugasPraktikum7;

// Dosen, Mahasiswa, dan Staff adalah SUBCLASS dari Civitas (pewarisan / "is-a")
class Civitas {
    protected String nama;
    protected String status;

    Civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    void tampil() {
        System.out.println("Nama   : " + nama);
        System.out.println("Status : " + status);
    }
}

class Dosen extends Civitas {
    String nidn;
    Dosen(String nama, String nidn) {
        super(nama, "Dosen Fakultas Teknik");
        this.nidn = nidn;
    }
    @Override void tampil() { super.tampil(); System.out.println("NIDN   : " + nidn); }
}

class Mahasiswa extends Civitas {
    String npm;
    Mahasiswa(String nama, String npm) {
        super(nama, "Mahasiswa Fakultas Teknik");
        this.npm = npm;
    }
    @Override void tampil() { super.tampil(); System.out.println("NPM    : " + npm); }
}

class Staff extends Civitas {
    String nip;
    Staff(String nama, String nip) {
        super(nama, "Staff Fakultas Teknik");
        this.nip = nip;
    }
    @Override void tampil() { super.tampil(); System.out.println("NIP    : " + nip); }
}
public class Soal6_Civitas {
    public static void main(String[] args) {
        Civitas[] data = {
            new Dosen("Dr. Udin", "0412345678"),
            new Mahasiswa("Ani", "2210001"),
            new Staff("Abar", "198701012010")
        };
        for (Civitas c : data) {
            c.tampil();
            System.out.println("-----");
        }
    }
}
