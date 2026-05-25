public class ElectricPokemon extends Pokemon {

    private int accuracy;
    private String electricMove;

    public ElectricPokemon(String name, int hp, int accuracy, String electricMove) {
        super(name, hp);
        this.accuracy = accuracy;
        this.electricMove = electricMove;
    }

    @Override
    public void speaks() {
        System.out.println(getName() + " says: Pikachuu!");
    }

    public void thunder() {
        System.out.println(getName() + " uses Thunder!");
    }

    public int getAccuracy() {
        return accuracy;
    }

    public String getElectricMove() {
        return electricMove;
    }

    public void setAccuracy(int accuracy) {
        this.accuracy = accuracy;
    }

    public void setElectricMove(String electricMove) {
        this.electricMove = electricMove;
    }
}