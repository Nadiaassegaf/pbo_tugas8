package tugas8;

import java.util.Scanner;

public class mainnilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah nilai: ");
        int jumlah = input.nextInt();

        double[] arr = new double[jumlah];

        for (int i = 0; i < jumlah; i++) {
            System.out.print("Nilai ke-" + (i + 1) + ": ");
            arr[i] = input.nextDouble();
        }

        nilai nilai = new nilai(arr);

        hasil_nilai hasil = nilai.hitungRataRata();

        System.out.println("\nRata-ratanya adalah: " + hasil.getRataRata());
    }
}
