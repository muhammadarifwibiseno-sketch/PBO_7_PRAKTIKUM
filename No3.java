package tugas_praktikum;

import java.util.Scanner;

public class No3 {

    static void tebakTanggalLahir(int bulan, int tanggal) {
 
        int langkah1 = bulan * 2;
        int langkah2 = langkah1 + 5;
        int langkah3 = langkah2 * 50;
        int langkah4 = langkah3 + tanggal;
        
        int hasilAkhir = langkah4 - 250;
        
        System.out.println("Hasil digit ajaib: " + hasilAkhir);
        System.out.println("(Digit depan adalah bulan, belakang adalah tanggal)");
    }

    public static void main(String[] args) {
        int bulan = 1; 
        int tanggal = 14;
        
        System.out.println("Input Bulan: " + bulan);
        System.out.println("Input Tanggal: " + tanggal);
        
        tebakTanggalLahir(bulan, tanggal);
    }
}

