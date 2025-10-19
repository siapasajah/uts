import java.util.ArrayList;

public class Order {
    private ArrayList<Menu> daftarPesanan = new ArrayList<>();

    public void tambahPesanan(Menu item) {
        daftarPesanan.add(item);
        System.out.println(item.getNama() + " ditambahkan ke pesanan.\n");
    }

    public void tampilkanPesanan() {
        if (daftarPesanan.isEmpty()) {
            System.out.println("Belum ada pesanan.\n");
            return;
        }

        System.out.println("=== Daftar Pesanan ===");
        for (Menu item : daftarPesanan) {
            item.tampilkan();
        }
        System.out.println("Total: Rp" + hitungTotal() + "\n");
    }

    public double hitungTotal() {
        double total = 0;
        for (Menu item : daftarPesanan) {
            total += item.getHarga();
        }
        return total;
    }
}