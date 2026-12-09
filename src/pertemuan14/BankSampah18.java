package pertemuan14;
import java.util.Scanner;
public class BankSampah18 {

    public static Scanner Tezzar = new Scanner(System.in);

    public static double[] inputSetoran(int n) {
        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = Tezzar.nextDouble();
        }
        return setoran;
    }
    public static void tampilSetoran(double[] setoran) {
        System.out.println("===== DAFTAR SETORAN NASABAH =====");

        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + " : " + setoran[i] + " kg");
        }
    }
    public static double totalSetoran(double[] setoran) {
        double total = 0;

        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }
        return total;
    }
    public static double hitungSaldo(double beratSetoran, double hargaPerKg) {
        return beratSetoran * hargaPerKg;
    }
    public static int nasabahTerbanyak(double[] setoran) {
        int indeksTerbesar = 0;

        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeksTerbesar]) {
                indeksTerbesar = i;
            }
        }
        return indeksTerbesar;
    }
    public static void main(String[] args) {

        int n;
        double hargaPerKg = 3000;

        System.out.print("Masukkan jumlah nasabah: ");
        n = Tezzar.nextInt();

        double[] setoran = inputSetoran(n);
        tampilSetoran(setoran);
        System.out.println("===== SALDO NASABAH =====");

        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], hargaPerKg);

            System.out.println("Saldo nasabah ke-" + (i + 1) + " : Rp" + saldo);
        }

        double total = totalSetoran(setoran);
        System.out.println("Total seluruh setoran = " + total + " kg");

        int indeks = nasabahTerbanyak(setoran);

        System.out.println("Nasabah dengan setoran terbanyak adalah nasabah ke-" + (indeks + 1));
        System.out.println("Berat setoran terbanyak = " + setoran[indeks] + " kg");

    }
}

