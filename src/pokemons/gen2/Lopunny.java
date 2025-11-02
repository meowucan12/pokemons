package pokemons.gen2;
import move.Charm;
import pokemons.gen1.Buneary;
import move.Quick_Attack;
import move.Tackle;
import ru.ifmo.se.pokemon.*;
public class Lopunny extends Buneary {
    public Lopunny(String name, int level) {
        super(name, level);
        this.addType(Type.NORMAL);
        this.setStats(65, 76, 84, 54, 96, 105);

        Tackle a4 = new Tackle();
        this.addMove(a4);

        Quick_Attack a5 = new Quick_Attack();
        this.addMove(a5);

        Charm a1 = new Charm();
        this.addMove(a1);
    }
}