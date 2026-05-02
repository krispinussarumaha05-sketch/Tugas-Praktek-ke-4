public class Goblin extends Monster {
    
    // Constructor Goblin yang menerima parameter name dan baseHp
    public Goblin(String name, int baseHp) {
        // Memanggil constructor superclass (Monster) menggunakan keyword super()
        super(name, baseHp);
    }

    @Override
    public void monsterSound() {
        System.out.println("Kikikik! Goblin mengendap-endap!");
    }
}