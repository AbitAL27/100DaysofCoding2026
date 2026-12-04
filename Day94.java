import java.util.Scanner;

public class day94 {

    public static void kelipatan(int a, int b, int c) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukan angka awal: ");
        a=sc.nextInt();

        System.out.print("Masukan angka akhir: ");
        b=sc.nextInt();

        System.out.print("Angka yang ingin di lipatkan: ");
        c=sc.nextInt();
        sc.close();

        for (int i = a; i <=b; i++) {
            if (i%c==0) { 
                System.out.print(i+" ");   
            }
            
        }
    }

    public static void main(String[] args) {
        kelipatan(0, 0, 0);
    }
    
}
