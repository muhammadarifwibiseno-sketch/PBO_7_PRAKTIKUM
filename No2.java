package tugas_praktikum;

import java.util.Scanner;

public class No2 {
    
    static int hitungKeliling(int p, int l) {
        return 2 * (p + l);
    }

    public static void main(String[] args) {
        int panjang = 10;
        int lebar = 5;
        
        int hasil = hitungKeliling(panjang, lebar);
        
        System.out.println("Panjang: " + panjang);
        System.out.println("Lebar: " + lebar);
        System.out.println("Keliling Persegi Panjang: " + hasil);
    }
}

