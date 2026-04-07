import rental.Kendaraan;
import rental.Mobil;
import rental.Motor;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Kendaraan> list = new ArrayList<>();
        list.add(new Mobil("B8055QU", "Esemka", 2019, 200000, 7));
        list.add(new Mobil("BH1208EK", "BYD", 2020, 250000, 5));
        list.add(new Motor("D4611NG", "Supra", 2018, 100000, 250));
        list.add(new Motor("DK3546EL", "Honda", 2021, 90000, 150));

        for (Kendaraan k : list) {
            k.displayInfo();
            System.out.println("Total Sewa 5 Hari: " + k.hitungHargaSewa(5));
            System.out.println("----------------------");
        }
    }
}