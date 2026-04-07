import game.Hero;
import game.HeroStrength;

public class Main {
    public static void main(String[] args) {

        Hero hero1 = new Hero("Asta", 100, 20);
        HeroStrength hero2 = new HeroStrength("Thor", 120, 30);

        hero1.display();
        System.out.println();
        hero2.display();

        System.out.println();

        hero1.berlatih();
        hero2.berlatih();

        System.out.println();

        hero1.terimaSerangan(50);
        hero2.terimaSerangan(50);

        System.out.println();

        hero1.display();
        System.out.println();
        hero2.display();
    }
}