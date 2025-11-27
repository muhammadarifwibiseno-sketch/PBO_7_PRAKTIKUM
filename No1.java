package tugas_praktikum;

class Mobil {
    String warna;
    
    void berjalan() {
        System.out.println("Mobil berwarna " + warna + " sedang berjalan.");
    }
}

public class No1 {
    public static void main(String[] args) {
        Mobil mobilSaya = new Mobil(); 
        mobilSaya.warna = "Merah";
        mobilSaya.berjalan();
    }
}

    
