package perusahaan;

public class Karyawan {
    private String idKaryawan;
    private String nama;
    private int tahunMasuk;
    private double gajiPokok;
    private double ratingKinerja;

    // Constructor dan validasi rating
    public Karyawan(String idKaryawan, String nama, int tahunMasuk,
                    double gajiPokok, double ratingKinerja) {
        this.idKaryawan = idKaryawan;
        this.nama = nama;
        this.tahunMasuk = tahunMasuk;
        this.gajiPokok = gajiPokok;

        // Validasi rating (1.0 - 5.0)
        if (ratingKinerja < 1.0 || ratingKinerja > 5.0) {
            this.ratingKinerja = 3.0;
        } else {
            this.ratingKinerja = ratingKinerja;
        }
    }
    // Method hitung gaji total
    public double hitungGajiTotal() {
        int masaKerja = 2026 - tahunMasuk;

        // Bonus loyalitas
        double bonus = gajiPokok * 0.05 * masaKerja;
        double total = gajiPokok + bonus;

        // Penalti jika rating kurang dari 2.5
        if (ratingKinerja < 2.5) {
            total = total * 0.9;
        }
        return total;
    }
    public void displayInfo() {
        System.out.println("ID: " + idKaryawan);
        System.out.println("Nama: " + nama);
        System.out.println("Tahun Masuk: " + tahunMasuk);
        System.out.println("Rating: " + ratingKinerja);
        System.out.println("Gaji Pokok: " + gajiPokok);
    }
    // Getter yang diperlukan
    public String getNama() {
        return nama;
    }
    public double getRatingKinerja() {
        return ratingKinerja;
    }
}