package Pertemuan7;

public class Civitas {
      String nama;
    String status;

    public Civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    public void printInfo() {
        System.out.println("Nama: " + nama + ", Status: " + status);
    }
}

class Dosen extends Civitas {
    String bidang;

    public Dosen(String nama, String bidang) {
        super(nama, "Dosen");
        this.bidang = bidang;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Bidang: " + bidang);
    }
}

class Mahasiswa extends Civitas {
    String npm;
    String kelas;

    public Mahasiswa(String nama, String npm, String kelas) {
        super(nama, "Mahasiswa");
        this.npm = npm;
        this.kelas = kelas;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("NPM: " + npm + ", Kelas: " + kelas);
    }
}

class Staff extends Civitas {
    String bagian;

    public Staff(String nama, String bagian) {
        super(nama, "Staff");
        this.bagian = bagian;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Bagian: " + bagian);
    }
}

 class DemoCivitas {
    public static void main(String[] args) {
        Dosen d = new Dosen("Dr. Ani", "Teknik Mesin");
        Mahasiswa m = new Mahasiswa("Budi", "20012345", "IF-1");
        Staff s = new Staff("Siti", "Administrasi");

        d.printInfo();
        System.out.println("");
        m.printInfo();
        System.out.println("");
        s.printInfo();
    }
}
