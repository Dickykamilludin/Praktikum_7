package Pertemuan7;

import java.util.Scanner;

public class PersegiPanjang {
    static double hitungKeliling(double panjang, double lebar) {
        return 2 * (panjang + lebar);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Panjang: ");
        double p = sc.nextDouble();
        System.out.print("Lebar: ");
        double l = sc.nextDouble();

        double keliling = hitungKeliling(p, l);
        System.out.println("Keliling = " + keliling);
        sc.close();
    }
}

