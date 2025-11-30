package tugas8;

public class nilai {
    private double[] data;

    public nilai(double[] data) {
        this.data = data;
    }

    public hasil_nilai hitungRataRata() {
        double total = 0;

        for (double n : data) {
            total += n;
        }

        double rata = total / data.length;

        return new hasil_nilai(rata); 
    }
}
