package tugas8;

import java.math.BigInteger;
import java.util.Scanner;

public class faktorial {
    
    public static BigInteger factorial(int n) {
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat >= 0: ");
        if (!sc.hasNextInt()) {
            System.out.println("not found .");
            return;
        }

        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Faktorial invalid .");
            return;
        }

        BigInteger hasil = factorial(n);
        System.out.println(n + "! = " + hasil.toString());
    }
}
