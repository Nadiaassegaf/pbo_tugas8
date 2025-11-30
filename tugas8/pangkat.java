package tugas8;

import java.util.Scanner;

public class pangkat {
    public static long pangkat(int a, int b) {
        long hasil = 1;
        for (int i = 1; i <= b; i++) {
            hasil = hasil * a;
        }
        return hasil;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        int a = input.nextInt();

        System.out.print("Masukkan pangkat : ");
        int b = input.nextInt();

        long hasil = pangkat(a, b);

        System.out.println(a + " ^ " + b + " = " + hasil);
    }
}
