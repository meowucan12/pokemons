package move;
import ru.ifmo.se.pokemon.*;
public class Pin_Missile extends PhysicalMove {
    public Pin_Missile() {
        super(Type.BUG, 25, 95, 0, 20);
    }

    @Override
    public String describe() {
        return "наносит урон Pin Missile";
    }
}
