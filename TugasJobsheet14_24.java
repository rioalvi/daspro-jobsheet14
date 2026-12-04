import java.util.Scanner;

public class TugasJobsheet14_24 {
    static int hitungTotalRekursif(int n, Scanner sc) {
        if (n == 0) {
            return (0);                                        
        } else {
            System.out.print("Masukkan angka ke-" + n + ": ");
            int angka = sc.nextInt();
            return (angka + hitungTotalRekursif(n - 1, sc));   
        }
    }

    static int hitungTotalIteratif(int n, Scanner sc) {
        int total = 0;
        for (int i = n; i >= 1; i--) {
            System.out.print("Masukkan angka ke-" + i + ": ");
            int angka = sc.nextInt();
            total = total + angka;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        System.out.print("Masukkan jumlah angka yang ingin dihitung (N): ");
        n = sc.nextInt();

        System.out.println("--- Fungsi Rekursif ---");
        int totalRekursif = hitungTotalRekursif(n, sc);
        System.out.println("Total dari " + n + " angka yang dimasukkan adalah: " + totalRekursif);

        System.out.println("--- Fungsi Iteratif ---");
        int totalIteratif = hitungTotalIteratif(n, sc);
        System.out.println("Total dari " + n + " angka yang dimasukkan adalah: " + totalIteratif);
    }
}