package move;
import ru.ifmo.se.pokemon.*;

public class Scratch extends PhysicalMove {
    public Scratch() {
        super(Type.NORMAL, 40, 100, 0, 35);
    }

    @Override
    public String describe() {
        return "наносит урон Scratch";
    }
}
