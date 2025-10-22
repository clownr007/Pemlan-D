import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Program Menghitung Lingkaran ===");
        System.out.print("Masukkan jari-jari lingkaran: ");
        double r = input.nextDouble();

        double luas = Math.PI * r * r;
        double keliling = 2 * Math.PI * r;

        System.out.println("\n=== Hasil Perhitungan ===");
        System.out.println("Jari-jari   : " + r);
        System.out.println("Luas        : " + luas);
        System.out.println("Keliling    : " + keliling);

        input.close();
    }
}