public class Minuman extends Menu {
    public Minuman(String nama, double harga) {
        super(nama, harga);
    }

    @Override
    public void tampilkan() {
        System.out.println("[Minuman] " + nama + " - Rp" + harga);
    }
}