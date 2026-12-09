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

     if (pilihanMenu <1 || pilihanMenu >6 ) {
      System.out.println("menu tidak tersedia");
      return 0;
     }

     return hargaItems [pilihanMenu -1] * banyakItem;
   }
   public static int hitungDiskon (int total,String kodePromo, Boolean isMember) {
      int persenDiskon = 0;

      if (kodePromo.equalsIgnoreCase("DISKON50")) {
         persenDiskon += 50;
      } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
         persenDiskon += 30;  
      } else {
         System.out.println("kode promo invalid");
      }

      if (isMember) {
         persenDiskon += 10;
      }
      return (total*persenDiskon) / 100;
   }
    public static void main(String[] args) {

      Scanner Tezzar = new Scanner(System.in);
      menu("Andi", true);

      int totalKesuluruhan = 0;
      String lanjut;

      do {
         System.out.print("masukkan nomor menu yang ingin anda pesan : ");
         int pilihanMenu = Tezzar.nextInt();

         if (pilihanMenu <1 || pilihanMenu >6) {
            System.out.println("menu tidak tersedia");
         } else {
               System.out.print("masukkan jumlah item yang ingin dipesan : ");
               int banyakItem = Tezzar.nextInt();

               int subTotal = hitungTotalHarga18(pilihanMenu, banyakItem);
               totalKesuluruhan += subTotal;
               System.out.println("total menu ini : Rp " + subTotal);
            }

         System.out.print("apakah ingin memesan menu lain (y/n) : ");
         lanjut = Tezzar.next();
      } while (lanjut.equalsIgnoreCase("y"));

      System.out.print("masukkan kode promo : ");
      String kodePromo = Tezzar.next();

      int besarDiskon = hitungDiskon(totalKesuluruhan,kodePromo,true);
      int totalBayar = totalKesuluruhan-besarDiskon;


      System.out.println("total keseluruhan untuk pesanan anda : Rp" + totalKesuluruhan);
      System.out.println("diskon : Rp : " + besarDiskon);
      System.out.println("total bayar :   Rp " + totalBayar);


   }
   
}
      
