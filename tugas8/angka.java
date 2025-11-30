package tugas8;

public class angka {

    public static void isiBarisan(int[] data) {
        data[0] = 6;
        for (int i = 1; i < data.length; i++) {
            data[i] = data[i - 1] * 2;
        }
    }

    public static void main(String[] args) {
        int[] barisan = new int[5]; 
        isiBarisan(barisan);

        System.out.print("Barisan Angka: ");
        for (int n : barisan) {
            System.out.print(n + " ");
        }
    }
}
