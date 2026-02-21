package latihan.pert.pkg3;

import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Jam masuk (1-12): ");
        int masuk = input.nextInt();
        
        System.out.println("Jam keluar (1-12): ");
        int keluar = input.nextInt();
        
        int lamaKerja;
        
        if (keluar > masuk) {
            lamaKerja = keluar - masuk;
        } else {
            lamaKerja = (12 - masuk) + keluar;
        }
        
        System.out.println("Lama bekerja = " + lamaKerja + " jam");
    }
}
