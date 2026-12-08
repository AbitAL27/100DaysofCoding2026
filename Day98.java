import java.util.Scanner;

public class day98 {

    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah suku Fibonacci (N): ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Masukkan bilangan bulat lebih dari 0.");
        } else {
            System.out.print("Deret Fibonacci 1-" + n + ": ");
            for (int i = 1; i <= n; i++) {
                System.out.print(fibonacci(i) + " ");
            }
            System.out.println();
        }

        input.close();
    }
}
