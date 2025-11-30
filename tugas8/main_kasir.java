package tugas8;

import java.util.Scanner;

public class main_kasir {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Program Kasir Overload Constructor ===");
        System.out.println("1. Harga saja");
        System.out.println("2. Harga + Jumlah");
        System.out.println("3. Harga + Jumlah + Diskon");
        System.out.print("Pilih menu (1-3): ");
        int menu = input.nextInt();

        kasir k; // objek kasir

        switch (menu) {
            case 1:
                System.out.print("Masukkan harga barang: ");
                double h1 = input.nextDouble();
                k = new kasir(h1);
                break;

            case 2:
                System.out.print("Masukkan harga barang: ");
                double h2 = input.nextDouble();
                System.out.print("Masukkan jumlah barang: ");
                int j2 = input.nextInt();
                k = new kasir(h2, j2);
                break;

            case 3:
                System.out.print("Masukkan harga barang: ");
                double h3 = input.nextDouble();
                System.out.print("Masukkan jumlah barang: ");
                int j3 = input.nextInt();
                System.out.print("Masukkan diskon (%): ");
                double d3 = input.nextDouble();
                k = new kasir(h3, j3, d3);
                break;

            default:
                System.out.println("Menu tidak valid!");
                return;
        }

        System.out.println("-------------------------------------");
        System.out.println("Total harga yang harus dibayar: " + k.hitungTotal());
    }
}
