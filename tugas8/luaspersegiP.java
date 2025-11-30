package tugas8;

public class luaspersegiP {
    public static int LuasHitam(PersegiPanjang luar, PersegiPanjang dalam) {
        int luasLuar = luar.hitungLuas();
        int luasDalam = dalam.hitungLuas();
        return luasLuar - luasDalam;
    }

    public static void main(String[] args) {
      
        int lebarDalam = 8;
        int tinggiDalam = 10;
        
        int lebarLuar = lebarDalam + 5; 
        int tinggiLuar = tinggiDalam + 4; 
    
        PersegiPanjang ppLuar = new PersegiPanjang(tinggiLuar, lebarLuar);
        
        PersegiPanjang ppDalam = new PersegiPanjang(tinggiDalam, lebarDalam);

        int luasHitam = LuasHitam(ppLuar, ppDalam);

        System.out.println("---  Perhitungan Luas Bidang Hitam ---");
        System.out.println("Dimensi PP Luar: " + ppLuar.getLebar() + " x " + ppLuar.getPanjang());
        System.out.println("Luas PP Luar: " + ppLuar.hitungLuas());
        System.out.println("-------------------------");
        System.out.println("Dimensi PP Putih: " + ppDalam.getLebar() + " x " + ppDalam.getPanjang());
        System.out.println("Luas PP Putih: " + ppDalam.hitungLuas());
        System.out.println("-------------------------");
        System.out.println("Luas Bidang Hitam: " + luasHitam + " satuan luas");
    }
}