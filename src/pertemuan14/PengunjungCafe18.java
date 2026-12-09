package pertemuan14;

public class PengunjungCafe18 {
    static void daftarPengunjung (String... namaPengunjung) {
        System.out.println("daftar nama pengunjung : ");
        for (String nama : namaPengunjung) {
            System.out.println("~ " + nama);

        }
    }
    public static void main(String[] args) {
       String [] tamu = {"Ali","Budi", "Citra"};
       daftarPengunjung(tamu);
    }
    
}
