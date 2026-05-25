public class WaterPokemon extends Pokemon {

    private int defence;
    private String waterAttack;

    public WaterPokemon(String name, int hp, int defence, String waterAttack) {
        super(name, hp);
        this.defence = defence;
        this.waterAttack = waterAttack;
    }

    @Override
    public void speaks() {
        System.out.println(getName() + " says: Splash!");
    }

    public void hydroPump() {
        System.out.println(getName() + " uses Hydro Pump!");
    }

    public int getDefence() {
        return defence;
    }

    public String getWaterAttack() {
        return waterAttack;
    }

    public void setDefence(int defence) {
        this.defence = defence;
    }

    public void setWaterAttack(String waterAttack) {
        this.waterAttack = waterAttack;
    }
}