public class Main {
    public static void main(String[] args) {
        // Instansiasi 1 objek Goblin
        // Memanggil constructor subclass yang secara internal menjalankan super()
        Goblin sly = new Goblin("Sly the Goblin", 50);

        // Instansiasi 1 objek Dragon
        // Memanggil constructor Dragon dengan parameter tambahan fireDamage
        Dragon ignis = new Dragon("Ignis the Red", 500, 150);

        // Memanggil method monsterSound untuk kedua objek
        System.out.println("--- Monster Faction Sighted! ---");
        System.out.print(sly.name + ": ");
        sly.monsterSound();

        System.out.print(ignis.name + ": ");
        ignis.monsterSound();
    }
}