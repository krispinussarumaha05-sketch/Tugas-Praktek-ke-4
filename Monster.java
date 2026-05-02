public class Monster {
    // Atribut protected agar bisa diakses oleh subclass
    protected String name;
    protected int baseHp;

    // Constructor untuk menset name dan baseHp
    public Monster(String name, int baseHp) {
        this.name = name;
        this.baseHp = baseHp;
    }

    public void monsterSound() {
        System.out.println("Grooaarrr! Monster mendekat!");
    }
}