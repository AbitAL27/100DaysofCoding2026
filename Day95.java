import java.util.Scanner;

public class day95 {

    public static double tambah(double a, double b) {
        return a + b;
    }

    public static double kurang(double a, double b) {
        return a - b;
    }

    public static double kali(double a, double b) {
        return a * b;
    }

    public static double bagi(double a, double b) {
        if (b == 0) {
            System.out.println("Peringatan: Pembagi tidak boleh nol!");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka pertama : ");
        double angka1 = input.nextDouble();

        System.out.print("Masukkan angka kedua   : ");
        double angka2 = input.nextDouble();

        double hasilTambah = tambah(angka1, angka2);
        double hasilKurang = kurang(angka1, angka2);
        double hasilKali = kali(angka1, angka2);
        double hasilBagi = bagi(angka1, angka2);

        System.out.println("\n=== HASIL PERHITUNGAN ===");
        System.out.println("Penjumlahan : " + hasilTambah);
        System.out.println("Pengurangan : " + hasilKurang);
        System.out.println("Perkalian   : " + hasilKali);
        System.out.printf("Pembagian   : %.2f%n", hasilBagi);

        input.close();
    }
}
