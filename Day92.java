import java.util.Scanner;

public class day92 {

    public static double angka(double a) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukan angka pecahan: ");
        return a = sc.nextDouble(); 
    }
    public static void main(String[] args) {
        System.out.println("Ceil: " + Math.ceil(angka(0)));
        System.out.println("Floor: " + Math.floor(angka(0)));
        System.out.println("Round: " + Math.round(angka(0)));
    }
    
}
