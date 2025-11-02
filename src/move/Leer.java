package move;
import ru.ifmo.se.pokemon.*;

public class Leer extends PhysicalMove {
    public Leer() {
        super(Type.NORMAL, 0, 100, 0, 30);
    }

    @Override
    public void applyOppEffects(Pokemon p) {
        p.setStats(-6, -6, -6, -6, -6, -6);
    }
    @Override
    public String describe() {
        return "наносит урон Leer";
    }
}