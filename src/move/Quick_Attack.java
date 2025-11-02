package move;
import ru.ifmo.se.pokemon.*;

public class Quick_Attack extends PhysicalMove {
    public Quick_Attack() {
        super(Type.BUG, 40, 100, 1, 30);
    }

    @Override
    public String describe() {
        return "наносит урон Quick_Attack";
    }
}