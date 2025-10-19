public class Menu {
    protected String nama;
    protected double harga;

    public Menu(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
    }

    public void tampilkan() {
        System.out.println(nama + " - Rp" + harga);
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }
}