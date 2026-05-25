public class Pokemon {

    private String name;
    private int hp;

    public Pokemon(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public void eats() {
        System.out.println(name + " is eating.");
    }

    public void speaks() {
        System.out.println(name + " makes a sound.");
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }
}