import java.util.Scanner;

public class day96 {

    public static int hitungLuasPersegi(int sisi) {
        if (sisi <= 0) {
            System.out.println("Peringatan: Panjang sisi harus lebih dari 0!");
            return 0;
        }
        return sisi * sisi;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan panjang sisi persegi: ");
        int panjangSisi = input.nextInt();

        int hasilLuas = hitungLuasPersegi(panjangSisi);

        if (hasilLuas > 0) 
            System.out.println("Luas persegi adalah: "+hasilLuas);
        }
}
