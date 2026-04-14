import perusahaan.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Karyawan> list = new ArrayList<>();
        // Data dummy untuk 5 karyawan sesuai soal
        list.add(new Karyawan("Roamer", "Reihan", 2020, 5000000, 2.0));
        list.add(new Developer("EXP", "Ucup", 2018, 6000000, 4.0, "Senior", 20));
        list.add(new Developer("Mage", "Frieren", 2024, 5500000, 2.8, "Mid", 15));
        list.add(new Manajer("Jungler", "Agus", 2015, 8000000, 4.8, "IT", 10));
        list.add(new Manajer("Goldlane", "Rafly", 2025, 7000000, 3.5, "HR", 3));
        double totalGaji = 0;
        double totalRating = 0;
        double maxGaji = 0;
        String namaTertinggi = "";
        for (int i = 0; i < list.size(); i++) {
            Karyawan k = list.get(i);
            k.displayInfo();
            double gaji = k.hitungGajiTotal();
            System.out.println("Total Gaji: Rp " + gaji);
            System.out.println("-----------------------");

            // Total anggaran
            totalGaji += gaji;
            // Cari gaji tertinggi
            if (gaji > maxGaji) {
                maxGaji = gaji;
                namaTertinggi = k.getNama();
            }
            // Total rating
            totalRating += k.getRatingKinerja();
        }
        System.out.println("Total Anggaran Gaji: Rp " + totalGaji);
        System.out.println("Gaji Tertinggi: " + namaTertinggi);
        System.out.println("Rata-rata Rating: " + (totalRating / list.size()));
    }
}