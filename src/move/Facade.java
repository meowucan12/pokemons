package move;
import ru.ifmo.se.pokemon.*;

public class Facade extends PhysicalMove {
    public Facade() {
        super(Type.NORMAL, 70, 100, 0, 20);
    }

    @Override
    public String describe() {
        return "наносит урон Facade";
    }
}
