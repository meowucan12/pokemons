
import pokemons.gen1.Buneary;
import pokemons.gen1.Chimchar;
import pokemons.gen1.Heracross;
import pokemons.gen2.Lopunny;
import pokemons.gen2.Monferno;
import pokemons.gen3.Infernape;
import ru.ifmo.se.pokemon.*;
public class Main {
    public static void main(String[] args){
        Buneary p1 = new Buneary("Pokemon", 0);
        Chimchar p2 = new Chimchar("Pokemon", 0);
        Heracross p3 = new Heracross("Pokemon", 0);
        Lopunny p4 = new Lopunny("Pokemon", 0);
        Monferno p5 = new Monferno("Pokemon", 0);
        Infernape p6 = new Infernape("Pokemon", 0);

        Battle battle = new Battle();
        battle.addAlly(p3);
        battle.addAlly(p5);
        battle.addFoe(p1);
        battle.addFoe(p2);
        battle.addFoe(p4);
        battle.addFoe(p6);
        battle.go();
    }
}
