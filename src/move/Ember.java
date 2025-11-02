package move;
import ru.ifmo.se.pokemon.*;

public class Ember extends PhysicalMove {
    public Ember() {
        super(Type.FIRE, 40, 100, 0, 25);
    }

    @Override
    public String describe() {
        return "наносит урон Ember";
    }
}
