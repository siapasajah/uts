import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Makanan nasiGoreng = new Makanan("Nasi Goreng Spesial", 20000);
        Makanan rotiBakar = new Makanan("Roti Bakar Coklat", 15000);
        Minuman kopi = new Minuman("Kopi Hitam", 10000);
        Minuman jus = new Minuman("Jus Jeruk", 12000);

        Order pesanan = new Order();

        int pilihan;
        do {
            System.out.println("\n=== Menu Arepan Ngopi Tah? ===");
            System.out.println("1. " + nasiGoreng.getNama() + " - Rp" + nasiGoreng.getHarga());
            System.out.println("2. " + rotiBakar.getNama() + " - Rp" + rotiBakar.getHarga());
            System.out.println("3. " + kopi.getNama() + " - Rp" + kopi.getHarga());
            System.out.println("4. " + jus.getNama() + " - Rp" + jus.getHarga());
            System.out.println("5. Tampilkan Pesanan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1: pesanan.tambahPesanan(nasiGoreng); break;
                case 2: pesanan.tambahPesanan(rotiBakar); break;
                case 3: pesanan.tambahPesanan(kopi); break;
                case 4: pesanan.tambahPesanan(jus); break;
                case 5: pesanan.tampilkanPesanan(); break;
                case 0: System.out.println("Terima kasih telah memesan di Arepan Ngopi Tah?!"); break;
                default: System.out.println("Pilihan tidak valid.\n");
            }
        } while (pilihan != 0);

        input.close();
    }
}