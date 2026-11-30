package pertemuan13;

import java.util.Scanner;

public class BioskopWithScanner18 {
   public static void main(String[] args) {
    
    Scanner Tezzar = new Scanner(System.in);
    int baris,kolom;
    String nama,pilihan;
    String[][]penonton = new String[4][2];

    while (true) {
        System.out.print("masukkan nama : ");
        nama = Tezzar.nextLine();
        System.out.print("masukkan baris: ");
        baris = Tezzar.nextInt();
       System.out.print("masukkan kolom: ");
       kolom = Tezzar.nextInt();
       Tezzar.nextLine();
       
       penonton[baris - 1][kolom - 1] = nama;

       System.out.print("input penonton lainnya? (y/n): ");
       pilihan = Tezzar.nextLine();

       if (pilihan.equalsIgnoreCase("n")) {
          break;
        
       }
        
    }
   }
    
    
}
