package latihan.pert.pkg3;

import java.util.Scanner;

public class Soal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        //input
        System.out.println("Masukan huruf pertama: ");
        char h1 = input.next().charAt(0);
        
        System.out.println("Masukan huruf kedua: ");
        char h2 = input.next().charAt(0);
        
        System.out.println("Masukan huruf ketiga: ");
        char h3 = input.next().charAt(0);
        
        //proses
        if ((h1 != 'a' && h1 != 'i' && h1 != 'u' && h1 != 'e' && h1 != 'o') && 
            (h2 == 'a' || h2 == 'i' || h2 == 'u' || h2 == 'e' || h2 == 'o') && 
            (h3 != 'a' && h3 != 'i' && h3 != 'u' && h3 != 'e' && h3 != 'o')) {
       
            System.out.println("Termasuk pola Konsonan-Vokal-Konsonan");
        } else {
            System.out.println("Bukan pola Konsonan-Vokal-Konsonan");
        }
    }
    
}
