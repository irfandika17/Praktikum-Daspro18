package pertemuan14;

import java.util.Scanner;

public class Kafe18 {
    public static void ubahNama (String nama) { 
      nama = "Tamu";
      System.out.println("di dalam fungsi : " + nama);

   }
    public static void main(String[] args) {
     String nama = "Andi";
     ubahNama(nama);
      System.out.println("di main : " + nama);
   }
   
}
