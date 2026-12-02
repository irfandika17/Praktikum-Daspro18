package pertemuan13;

import java.util.Scanner;

public class TugasMandiri18 {

    public static void main(String[] args) {
        
        Scanner Tezzar = new Scanner(System.in);

        int [][] survei = new int [10][6];

        for (int i = 0; i < survei.length; i++) {
            System.out.println("input nilai responden ke-" +(i+1));
            for (int j = 0; j < survei[i].length; j++) {
                System.out.print("nilai pertanyaan ke-" +(j+1) + ": ");
                survei[i][j] = Tezzar.nextInt();
                
            }
            
        }
        System.out.println("==rata responden==");

        for (int i = 0; i < survei.length; i++) {
            double total = 0;
            for (int j = 0; j < survei[i].length; j++) {
                total= total + survei[i][j];
            }
            double rata = total/survei[i].length;
            System.out.println("rata responden ke-" +(i+1) + ": " + rata);
        }
        System.out.println("==rata pertanyaan==");

        for (int j = 0; j < survei[0].length; j++) {
            double total = 0;
            for (int i = 0; i < survei.length; i++) {
                total= total + survei[i][j];
            }
            double rata = total / survei.length;
            System.out.println("rata pertanyaan ke-" + (j+1) + ": " + rata);
            
        }
        System.out.println("==rata keseluruhan==");
        double total = 0;
        int jumlahData= 0;

        for (int i = 0; i < survei.length; i++) {
            for (int j = 0; j < survei[j].length; j++) {
                total = total + survei[i][j];
                jumlahData = jumlahData + 1;
            }
        }

        double rataTotal = total/jumlahData;
        System.out.println("rata keseluruhan : " + rataTotal);



    }
    
}
