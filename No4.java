package tugas_praktikum;

class SumpahPemuda {
  
    public SumpahPemuda() {
        System.out.println("Kami putra dan putri Indonesia,");
    }
    
    public void tampilkanSumpah() {
        System.out.println("1. Mengaku bertumpah darah yang satu, tanah air Indonesia.");
        System.out.println("2. Mengaku berbangsa yang satu, bangsa Indonesia.");
        System.out.println("3. Menjunjung bahasa persatuan, bahasa Indonesia.");
    }
}

public class No4 {
    public static void main(String[] args) {
        // Saat 'new' dipanggil, konstruktor berjalan dan mencetak kalimat pertama
        SumpahPemuda sp = new SumpahPemuda();
        
        sp.tampilkanSumpah();
    }
}

