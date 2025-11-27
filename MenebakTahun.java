package Pertemuan7;

import java.util.Scanner;

public class MenebakTahun {
    static int encodeBulanTanggal(int bulan, int tanggal) {
        return bulan * 100 + tanggal;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan bulan (1-12): ");
        int bulan = sc.nextInt();
        System.out.print("Masukkan tanggal (1-31): ");
        int tanggal = sc.nextInt();

        int hasil = encodeBulanTanggal(bulan, tanggal);
        System.out.println("Hasil akhir (kode) = " + hasil);
        sc.close();
    }
}


