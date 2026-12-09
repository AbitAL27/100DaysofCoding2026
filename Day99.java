import java.util.Scanner;

public class day99 {

    public static boolean isPrima(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan batas maksimal N: ");
        int n = input.nextInt();

        System.out.print("Deretan bilangan prima 1-" + n + ": ");
        for (int i = 1; i <= n; i++) {
            if (isPrima(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();

        input.close();
    }
}
