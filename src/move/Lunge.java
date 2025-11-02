package move;
import ru.ifmo.se.pokemon.*;
public class Lunge extends PhysicalMove {
    public Lunge() {
        super(Type.BUG, 80, 100, 0, 15);
    }

    @Override
    public void applyOppEffects(Pokemon p) {
        p.attack(p);
    }

    @Override
    public String describe() {
        return "наносит урон Lunge";
    }
}
