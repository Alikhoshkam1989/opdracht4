//Pull request update
public class Main {

    public static void main(String[] args) {

        FirePokemon charizard =
                new FirePokemon("Charizard", 100, 90, "Flame Thrower");

        WaterPokemon squirtle =
                new WaterPokemon("Squirtle", 95, 80, "Hydro Pump");

        GrassPokemon bulbasaur =
                new GrassPokemon("Bulbasaur", 90, 12, "Leaf Storm");

        ElectricPokemon pikachu =
                new ElectricPokemon("Pikachu", 85, 99, "Thunder");

        charizard.speaks();
        charizard.flameThrower();

        squirtle.speaks();
        squirtle.hydroPump();

        bulbasaur.speaks();
        bulbasaur.leafStorm();

        pikachu.speaks();
        pikachu.thunder();
    }
}