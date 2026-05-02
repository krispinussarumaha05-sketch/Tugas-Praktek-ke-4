public class Dragon extends Monster {
    private int fireDamage;

    // Constructor Dragon yang menset atribut tambahan fireDamage
    public Dragon(String name, int baseHp, int fireDamage) {
        // Mengirim data name dan baseHp ke constructor superclass (Monster)
        super(name, baseHp);
        this.fireDamage = fireDamage;
    }

    @Override
    public void monsterSound() {
        System.out.println("ROOAAR! Naga menyemburkan api!");
    }
}