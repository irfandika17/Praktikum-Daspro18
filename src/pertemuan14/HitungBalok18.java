package pertemuan14;
import java.util.Scanner;
public class HitungBalok18 {
    
    public static void main(String[] args) {
        Scanner Tezzar = new Scanner(System.in);

        int p, l, t, luas, vol;

        System.out.print("Masukkan panjang:");
        p = Tezzar.nextInt();

        System.out.print("Masukkan lebar:");
        l = Tezzar.nextInt();

        System.out.print("Masukkan tinggi:");
        t = Tezzar.nextInt();

        luas = p * l;
        System.out.println("Luas persegi panjang adalah = " + luas);

        vol = p * l * t;
        System.out.println("Volume balok adalah = " + vol);
       
    }
    static int hitungLuas(int pjg, int lb) {
        int luas = pjg * lb;
        return luas;
    }
     static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a,b) * tinggi;
        return volume;
    }
}
    