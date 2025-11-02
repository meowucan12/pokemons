package move;
import ru.ifmo.se.pokemon.*;

public class Charm extends PhysicalMove {
    public Charm() {
        super(Type.FAIRY, 0, 100, 0, 20);
    }

    @Override
    public void applyOppEffects(Pokemon p) {
        p.setStats(-6, -6, -6, -6, -6, -6);
    }
    @Override
    public String describe() {
        return "наносит урон Charm";
    }
}