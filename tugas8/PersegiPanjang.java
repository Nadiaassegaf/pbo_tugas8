package tugas8;

public class PersegiPanjang {
  
    private int p;
    private int l;

    public PersegiPanjang(int panjang, int lebar) {
        this.p = panjang;
        this.l = lebar;
    }

  
    public int getPanjang() {
        return p;
    }

    public int getLebar() {
        return l;
    }

    public int hitungLuas() {
        return p * l;
    }
}