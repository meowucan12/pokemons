    package move;
    import ru.ifmo.se.pokemon.*;

    public class Tackle extends PhysicalMove {
        public Tackle() {
            super(Type.BUG, 40, 100, 0, 35);
        }

        @Override
        public String describe() {
            return "наносит урон Tackle";
        }
    }