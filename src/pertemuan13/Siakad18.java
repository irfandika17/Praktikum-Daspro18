package pertemuan13;
import java.util.Scanner;
public class Siakad18 {
    public static void main(String[] args) {
        
        Scanner Tezzar = new Scanner(System.in);
       
        System.out.print("masukkan jumlah mahasiswa : ");
        int jumlahMahasiswa = Tezzar.nextInt();
        System.out.print("masukkan jumlah mata kuliah : ");
        int jumlahMatkul = Tezzar.nextInt();

         int[][] nilai = new int [jumlahMahasiswa][jumlahMatkul];

        for (int i = 0; i < nilai.length; i++) { 
        System.out.println("Input nilai mahasiswa ke-" + (i + 1)); 
        double totalPerSiswa = 0;

        for (int j = 0; j < nilai[i].length; j++) { 
        System.out.print("Nilai mata kuliah " + (j + 1) + ": "); 
        nilai[i][j] = Tezzar.nextInt(); 
        totalPerSiswa += nilai[i][j];

        } 
        System.out.println("nilai rata-rata : " + totalPerSiswa / nilai[i].length);

     } 
     System.out.println("\n==========================");
     System.out.println("rata-rata nilai setiap mata kuliah :");
     
     for (int j = 0; j < nilai[0].length; j++) {
        double totalPerMatkul = 0;

        for (int i = 0; i < nilai.length; i++) {
            totalPerMatkul += nilai[i][j];
            
        }
        System.out.println("mata kuliah " + (j+1) + ": " + totalPerMatkul/nilai.length);
     }


    }
    
}
