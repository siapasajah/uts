public class Makanan extends Menu {
    public Makanan(String nama, double harga) {
        super(nama, harga);
    }

    @Override
    public void tampilkan() {
        System.out.println("[Makanan] " + nama + " - Rp" + harga);
    }
}