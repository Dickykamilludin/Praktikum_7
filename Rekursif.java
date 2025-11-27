package Pertemuan7;

public class Rekursif {
    static long factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    static void countdown(int n) {
        if (n <= 0) {
            System.out.println("Selesai!");
            return;
        }
        System.out.println(n);
        countdown(n - 1); 
    }

    public static void main(String[] args) {
        System.out.println("5! = " + factorial(5));
        System.out.println("Countdown dari 5:");
        countdown(5);
    }
}
