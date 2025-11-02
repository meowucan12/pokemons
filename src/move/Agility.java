package move;
import ru.ifmo.se.pokemon.*;

public class Agility extends PhysicalMove {
    public Agility() {
        super(Type.PSYCHIC, 0, 0, 0, 30);
    }

    @Override
    public void applyOppEffects(Pokemon Agility) {
        Agility.setStats(+6, +6, +6, +6, +6, +6);
    }
    @Override

    public String describe() {
        return "наносит психологический урон Physics";
    }
}