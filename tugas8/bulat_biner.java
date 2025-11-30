package tugas8;

import java.util.Scanner;

public class bulat_biner {

    public static String decimalToBinary(int n) {
        if (n == 0) return "0";

        String hasil = "";
        while (n > 0) {
            int sisa = n % 2;
            hasil = sisa + hasil; 
            n = n / 2;
        }
        return hasil;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan bulat: ");
        int angka = input.nextInt();

        String biner = decimalToBinary(angka);

        System.out.println("Bilangan binernya adalah: " + biner);
    }
}
