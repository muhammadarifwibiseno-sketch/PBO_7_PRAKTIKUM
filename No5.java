package tugas_praktikum;
public class No5 {
    
    static void hitungMundur(int angka) {
        if (angka == 0) {
            System.out.println("Selesai!"); 
        } else {
            System.out.println(angka);
            hitungMundur(angka - 1); 
        }
    }

    public static void main(String[] args) {
        System.out.println("Mulai hitung mundur:");
        hitungMundur(5);
    }
}

