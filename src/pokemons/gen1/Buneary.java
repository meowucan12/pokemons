package pokemons.gen1;
import move.Agility;
import ru.ifmo.se.pokemon.*;
public class Buneary extends Pokemon {
    public Buneary(String name, int level) {
        super(name, level);
        this.addType(Type.NORMAL);
        this.setStats(55, 66, 44, 44, 56, 85);



        Agility a3 = new Agility();
        this.addMove(a3);


    }
}