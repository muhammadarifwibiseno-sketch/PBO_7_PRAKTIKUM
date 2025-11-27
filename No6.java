package tugas_praktikum;

class Civitas {
    String nama;
    String fakultas = "Fakultas Teknik";
    
    void tampilInfoDasar() {
        System.out.println("Nama: " + nama + " | " + fakultas);
    }
}

// Child Classes
class Dosen extends Civitas {
    String nidn;
    
    void mengajar() {
        System.out.println(nama + " (Dosen) sedang mengajar.");
    }
}

class Mahasiswa extends Civitas {
    String npm;
    
    void belajar() {
        System.out.println(nama + " (Mahasiswa) sedang belajar.");
    }
}

class Staff extends Civitas {
    String bagian;
    
    void bekerja() {
        System.out.println(nama + " (Staff) sedang bekerja di bagian " + bagian);
    }
}

public class No6 {
    public static void main(String[] args) {
        Dosen d = new Dosen();
        d.nama = "Pak Budi";
        d.nidn = "12345";
        
        Mahasiswa m = new Mahasiswa();
        m.nama = "Ani";
        m.npm = "54321";
        
        d.tampilInfoDasar(); 
        d.mengajar();        
        
        m.tampilInfoDasar();
        m.belajar();
    }
}

