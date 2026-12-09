package pertemuan14;
import java.util.Scanner;
public class RekapLaundry {
    public static String[] namaLayanan = {"Cuci Kering","Cuci Setrika","Setrika Saja","Express"};

    public static int[] hargaPerKg = {6000, 8000, 5000, 12000};

    public static String[] hari = {"Senin", "Selasa", "Rabu","Kamis", "Jumat", "Sabtu"};

    public static void inputData(Scanner Tezzar, int[][] data) {
        System.out.println("==== INPUT DATA BERAT CUCIAN =====");

        for (int i = 0; i < data.length; i++) {
            System.out.println("\nLayanan: " + namaLayanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat hari " + hari[j] + " (kg): ");
                data[i][j] = Tezzar.nextInt();
            }
        }
    }
    public static void tampilData(int[][] data) {
        System.out.println("================ REKAP BERAT CUCIAN ================");

        System.out.printf("%-18s %-12s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf("%-10s", h);
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s Rp%-10d",
                    namaLayanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
            }
            System.out.println();
        }
    }
    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }
    public static void layananTertinggi(int[][] data) {
        int indeksTerbesar = 0;

        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) >
                totalPerLayanan(data, indeksTerbesar)) {

                indeksTerbesar = i;
            }
        }

        System.out.println("===== LAYANAN DENGAN CUCIAN TERTINGGI =====");
        System.out.println("Nama layanan : " + namaLayanan[indeksTerbesar]);
        System.out.println("Total cucian : " + totalPerLayanan(data, indeksTerbesar) + " kg");
    }
    public static int hariTersibuk(int[][] data) {
        int indeksHari = 0;
        int totalTerbesar = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }

            if (totalHari > totalTerbesar) {
                totalTerbesar = totalHari;
                indeksHari = j;
            }
        }
        return indeksHari;
    }
    public static void tampilPendapatan(int[][] data) {
        int totalPendapatan = 0;

        System.out.println("===== PENDAPATAN LAUNDRY =====");

        for (int i = 0; i < data.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            int pendapatan = totalBerat * hargaPerKg[i];

            totalPendapatan += pendapatan;

            System.out.println(namaLayanan[i] + " : Rp" + pendapatan);
        }
        System.out.println("======================");
        System.out.println("Total pendapatan : Rp" + totalPendapatan);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[][] data = new int[4][6];
        inputData(input, data);

        tampilData(data);

        layananTertinggi(data);

        int indeksHari = hariTersibuk(data);
        System.out.println("===== HARI TERSIBUK =====");
        System.out.println("Hari tersibuk : " + hari[indeksHari]);

        tampilPendapatan(data);
    }
}


