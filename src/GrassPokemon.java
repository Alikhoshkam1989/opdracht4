public class GrassPokemon extends Pokemon {

    private int level;
    private String leafAttack;

    public GrassPokemon(String name, int hp, int level, String leafAttack) {
        super(name, hp);
        this.level = level;
        this.leafAttack = leafAttack;
    }

    @Override
    public void speaks() {
        System.out.println(getName() + " says: Graaass!");
    }

    public void leafStorm() {
        System.out.println(getName() + " uses Leaf Storm!");
    }

    public int getLevel() {
        return level;
    }

    public String getLeafAttack() {
        return leafAttack;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setLeafAttack(String leafAttack) {
        this.leafAttack = leafAttack;
    }
}