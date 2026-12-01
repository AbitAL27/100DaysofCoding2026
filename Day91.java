import java.util.Scanner;

public class day91 {

    public static String predikat(int nilai) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Masukan nilai: ");
        nilai=sc.nextInt();

        sc.close();

        if (nilai < 0 || nilai > 100) {
            return "Nilai tidak valid";
        }

        if (nilai >= 85) {
            return "A";
        }else if (nilai >= 75) {
            return "B";
        }else if (nilai >= 60) {
            return "C";
        }else {
            return "D";
        }
    }

    public static void main(String[] args) {
        System.out.println(predikat(0));
    }
    
}
