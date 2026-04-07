package rental;

public class Kendaraan {
    String nomorPolisi;
    String merk;
    int tahunProduksi;
    double hargaSewaDasar;

    public Kendaraan(String nomorPolisi, String merk, int tahunProduksi, double hargaSewaDasar) {
        this.nomorPolisi = nomorPolisi;
        this.merk = merk;
        this.tahunProduksi = tahunProduksi;
        this.hargaSewaDasar = hargaSewaDasar;
    }
    public void displayInfo() {
        System.out.println("No Plat Polisi: " + nomorPolisi);
        System.out.println("Merek: " + merk);
        System.out.println("Tahun: " + tahunProduksi);
        System.out.println("Harga Dasar: " + hargaSewaDasar);
    }
    public double hitungHargaSewa(int hari) {
        double total = hargaSewaDasar * hari;

        if (tahunProduksi < 2015) {
            total = total - (0.1 * total);
        }
        return total;
    }
}