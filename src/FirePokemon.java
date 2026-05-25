public class FirePokemon extends Pokemon {

    private int attack;
    private String specialMove;

    public FirePokemon(String name, int hp, int attack, String specialMove) {
        super(name, hp);
        this.attack = attack;
        this.specialMove = specialMove;
    }

    @Override
    public void speaks() {
        System.out.println(getName() + " says: Fiiire!");
    }

    public void flameThrower() {
        System.out.println(getName() + " uses Flame Thrower!");
    }

    public int getAttack() {
        return attack;
    }

    public String getSpecialMove() {
        return specialMove;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public void setSpecialMove(String specialMove) {
        this.specialMove = specialMove;
    }
}