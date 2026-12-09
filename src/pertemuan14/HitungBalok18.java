package pertemuan14;
import java.util.Scanner;
public class HitungBalok18 {
    static int hitungLuas(int pjg, int lb) {
        int luas = pjg * lb;
        return luas;
    }
    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }
    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        int luasPermukaan = 2 * (
            hitungLuas(p, l) +
            hitungLuas(p, t) +
            hitungLuas(l, t)
        );

        return luasPermukaan;
    }

    public static void main(String[] args) {
        Scanner Tezzar = new Scanner(System.in);

        int p, l, t, luasPermukaan, vol;

        for (int i = 1; i <= 3; i++) {
            System.out.println("Balok ke-" + i);

            System.out.print("Masukkan panjang: ");
            p = Tezzar.nextInt();

            System.out.print("Masukkan lebar: ");
            l = Tezzar.nextInt();

            System.out.print("Masukkan tinggi: ");
            t = Tezzar.nextInt();

            luasPermukaan = hitungLuasPermukaanBalok(p, l, t);
            vol = hitungVolume(t, p, l);

            System.out.println("Luas permukaan balok = " + luasPermukaan);
            System.out.println("Volume balok = " + vol);
        }

       
    }
}
    

 