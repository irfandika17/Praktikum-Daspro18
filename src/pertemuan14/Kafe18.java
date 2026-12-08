package pertemuan14;

import java.util.Scanner;

public class Kafe18 {
   public static void menu(String namaPelanggan, boolean isMember) {
      System.out.println("selamat datang " + namaPelanggan + "!");

      if (isMember) {
         System.out.println("anda adalah member, dapatkan diskon 10% untuk setiap pembelian! ");
      }

    System.out.println("======= MENU RESTO KAFE =======");
    System.out.println("1. Kopi Hitam - Rp 15,000");
    System.out.println("2. Cappuccino - Rp 20,000");
    System.out.println("3. Latte - Rp 22,000");
    System.out.println("4. Teh Tarik - Rp 12,000");
    System.out.println("5. Roti Bakar - Rp 10,000");
    System.out.println("6. Mie Goreng - Rp 18,000");
    System.out.println("===============================");
}
 public static int hitungTotalHarga18 (int pilihanMenu, int banyakItem) { 
     int [] hargaItems = {15000,20000,22000,12000,10000,18000};

     int hargaTotal = hargaItems[pilihanMenu -1] * banyakItem;
     return hargaTotal;
   }
    public static void main(String[] args) {

      Scanner Tezzar = new Scanner(System.in);
      menu("Andi", true);

      System.out.print("masukkan nomor menu yang ingin anda pesan : ");
      int pilihanMenu = Tezzar.nextInt();
      System.out.print("masukkan jumlah item yang ingin dipesan : ");
      int banyakItem = Tezzar.nextInt();

      int totalBayar = hitungTotalHarga18(pilihanMenu, banyakItem);

      System.out.println("total harga untuk pesanan anda : Rp" +totalBayar);
   }
   
}

// int totalBayar = hitungTotalHarga18(pilihanMenu, banyakItem);
