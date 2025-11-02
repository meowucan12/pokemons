package pokemons.gen3;
import pokemons.gen2.Monferno;
import move.Ember;
import move.Leer;
import move.Scratch;
import ru.ifmo.se.pokemon.*;
public class Infernape extends Monferno {
    public Infernape(String name, int level) {
        super(name, level);
        this.addType(Type.FIRE);
        this.addType(Type.FIGHTING);
        this.setStats(76, 104, 71, 104, 71, 108);

        Leer a2 = new Leer();
        this.addMove(a2);

        Ember a3 = new Ember();
        this.addMove(a3);

        Scratch a4 = new Scratch();
        this.addMove(a4);
    }
}
