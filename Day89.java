import java.util.Scanner;
public class day89 {
    static Scanner sc = new Scanner(System.in);
    static int a() {
        System.out.print("Masukan tahun lahir: ");
        return sc.nextInt();
    }
    public static void main(String[] args) {
        String c = (a()%2==0)? "Tahun lahir anda genap" :
        "Tahun lahir anda ganjil";
        System.out.println(c);
    }
}
