package pokemons.gen1;
import move.Leer;
import move.Lunge;
import move.Pin_Missile;
import ru.ifmo.se.pokemon.*;
public class Heracross extends Pokemon {
    public Heracross(String name, int level) {
        super(name, level);
        this.setType(Type.BUG, Type.FIGHTING);
        this.setStats(80, 125, 75, 40, 95, 85);

        Leer a2 = new Leer();
        this.addMove(a2);

        Lunge a3 = new Lunge();
        this.addMove(a3);

        Pin_Missile a1 = new Pin_Missile();
        this.addMove(a1);
    }
}
