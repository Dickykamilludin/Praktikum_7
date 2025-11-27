package Pertemuan7;

import java.util.Scanner;

public class MahasiswaThis {
      String nama;
    String npm;
    String kelas;

    public MahasiswaThis(String nama, String npm, String kelas) {
        this.nama = nama;
        this.npm = npm;
        this.kelas = kelas;
    }

    public void tampilkan() {
        System.out.println("Nama: " + this.nama);
        System.out.println("NPM: " + this.npm);
        System.out.println("Kelas: " + this.kelas);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nama: ");
        String nama = sc.nextLine();
        System.out.print("NPM: ");
        String npm = sc.nextLine();
        System.out.print("Kelas: ");
        String kelas = sc.nextLine();

        MahasiswaThis m = new MahasiswaThis(nama, npm, kelas);
        System.out.println("\nData Mahasiswa:");
        m.tampilkan();
        sc.close();
    }
}
