package pertemuan13;

import java.util.Scanner;

public class BioskopWithScanner18 {
   public static void main(String[] args) {
    
    Scanner Tezzar = new Scanner(System.in);
    int baris,kolom,pilihanMenu;
    String nama,pilihan;
    String[][]penonton = new String[4][2];

    while (true) {
      System.out.println(" MENU BIOSKOP : ");
      System.out.println("1. Input data penonton");
      System.out.println("2. Tampilkan daftar penonton");
      System.out.println("3. Exit");
      System.out.print("\nMasukkan Menu : ");
      pilihanMenu=Tezzar.nextInt();
      Tezzar.nextLine();

       if (pilihanMenu == 1) {

    while (true) {
        System.out.print("masukkan nama : ");
        nama = Tezzar.nextLine();
      while (true) {
         System.out.print("masukkan baris : ");
         baris = Tezzar.nextInt();
         System.out.print("masukkan kolom : ");
         kolom = Tezzar.nextInt();

         if (baris >=1 && baris <=4 && kolom >=1 && kolom <=2) {
            if (penonton[baris-1][kolom-1] !=null) {
               System.out.println("kursi yang dipilih sudah terisi");
               
            } else {
               penonton[baris-1][kolom-1] = nama;
               break;
            }
            
         } else {
            System.out.println("jumlah baris dan kolom tidak valid ");
         }
      }
        Tezzar.nextLine();

       System.out.print("input penonton lainnya? (y/n): ");
       pilihan = Tezzar.nextLine();

       if (pilihan.equalsIgnoreCase("n")) {
          break;
        
       }
        
    }
 
    } else if (pilihanMenu == 2) {

      System.out.println("DAFTAR MENU PENONTON :");

      for (int i = 0; i < penonton.length; i++) {
          String [] tampilKolom = new String[penonton[i].length];
          for (int j = 0; j < penonton[i].length; j++) {
            if (penonton[i][j] == null) {
               tampilKolom[j] = "***";

            } else {
               tampilKolom[j] = penonton[i][j];
            }
            
          }
          System.out.println("penonton pada baris ke-" + (i+1) + ": " + String.join("," , tampilKolom));
      }
      
    } else if (pilihanMenu == 3) {

      System.out.println("Program selesai");
      break;
      
    }
        
   }
 }
    
 }
