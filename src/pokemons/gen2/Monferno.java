package pokemons.gen2;
import move.Scratch;
import pokemons.gen1.Chimchar;
import move.Ember;
import move.Leer;
import ru.ifmo.se.pokemon.*;
public class Monferno extends Chimchar {
    public Monferno(String name, int level) {
        super(name, level);
        this.addType(Type.FIRE);
        this.addType(Type.FIGHTING);
        this.setStats(64, 78, 52, 78, 52, 81);

        Leer a2 = new Leer();
        this.addMove(a2);

        Ember a3 = new Ember();
        this.addMove(a3);

        Scratch a1 = new Scratch();
        this.addMove(a1);
    }
}