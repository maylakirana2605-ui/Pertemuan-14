import java.util.Scanner;

public class Kafe19 {
    public static void Menu(String namaPelanggan, boolean isMember, String kodePromo) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember){
            System.out.println("Anda adalah member!");
        }

        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            System.out.println("Diskon tambahan 50%");
        } else if (kodePromo.equalsIgnoreCase("DISKON30")){
            System.out.println("Diskon tambahan 30%");
        } else {
            System.out.println("Kode promo invalid");
        }

        System.out.println("==== MENU RESTO KAFE ====");
        System.out.println("1. Kopi Hitam - Rp 15.000");
        System.out.println("2. Cappuchino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silahkan pilih menu yang anda inginkan.");
    }

    public static int hitungTotalHarga (int pilihanMenu, int jumlahPesanan, String kodePromo) {
    int[] harga = {15000, 20000, 22000, 12000, 10000, 18000};
    int total = harga[pilihanMenu - 1] * jumlahPesanan;

    if (kodePromo.equalsIgnoreCase("DISKON50")) {
        System.out.println("Diskon 50%");
        total -= total * 50 / 100;
    } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
        System.out.println("Diskon 30%");
        total -= total * 30 / 100;
    } else {
        System.out.println("Kode promo invalid");
    }

    return total;
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        Menu("Budi", true, "DISKON50");
        
        System.out.println("Masukkan nomor menu yang ingin Anda pesan: ");
        int pilihanMenu = sc.nextInt();
        System.out.println("Masukkan jumlah item yang ingin dipesan: ");
        int banyakItems = sc.nextInt();
        System.out.println("Masukkan kode promo: ");
        String kodePromo = sc.next();
        
       int totalBayar = hitungTotalHarga(pilihanMenu, banyakItems, kodePromo);

        System.out.println("Total harga untuk pesanan Anda: Rp " + totalBayar);
    }
}


