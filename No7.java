package tugas_praktikum;

import java.util.Scanner;

class DataMahasiswa {
    String nama;
    String npm;
    String kelas;

    public DataMahasiswa(String nama, String npm, String kelas) {
        this.nama = nama;   // this.nama merujuk ke atribut kelas, nama merujuk ke parameter
        this.npm = npm;
        this.kelas = kelas;
    }

    void tampilkanData() {
        System.out.println("\n=== Data Mahasiswa ===");
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }
}

public class No7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Nama: ");
        String inNama = input.nextLine();

        System.out.print("Masukkan NPM: ");
        String inNpm = input.nextLine();

        System.out.print("Masukkan Kelas: ");
        String inKelas = input.nextLine();

        // Membuat objek dengan data input
        DataMahasiswa mhs = new DataMahasiswa(inNama, inNpm, inKelas);
        
        mhs.tampilkanData();
        
        input.close();
    }
}

