package latihan.pert.pkg3;

import java.util.Scanner;

public class Soal2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Masukan sisi 1: ");
        int s1 = input.nextInt();
        
        System.out.println("Masukan sisi 2: ");
        int s2 = input.nextInt();
        
        System.out.println("Masukan sisi 3: ");
        int s3 = input.nextInt();
        
        if (s1 == s2 && s2 == s3) {
            System.out.println("Termasuk Kubus");
        } else {
            System.out.println("Bukan Kubus");
        }
    }
}
