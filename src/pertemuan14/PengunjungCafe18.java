package pertemuan14;

public class PengunjungCafe18 {
    static void daftarPengunjung (int nomorMeja, String... namaPengunjung) {
        System.out.println("nomor meja : " +nomorMeja);
        System.out.println("daftar nama pengunjung : ");


        for (String nama : namaPengunjung) {
            System.out.println("~ " + nama);

        }
    }
    public static void main(String[] args) {
       String [] tamu = {"Ali","Budi", "Citra"};
       daftarPengunjung(3,tamu);
    }
    
}
