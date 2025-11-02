package pokemons.gen1;
import move.Facade;
import move.Leer;
import move.Scratch;
import ru.ifmo.se.pokemon.*;
public class Chimchar extends Pokemon {
    public Chimchar(String name, int level) {
        super(name, level);
        this.addType(Type.FIRE);
        this.setStats(44, 58, 44, 58, 44, 61);

        Leer a2 = new Leer();
        this.addMove(a2);

        Scratch a3 = new Scratch();
        this.addMove(a3);

        Facade a1 = new Facade();
        this.addMove(a1);
    }
}