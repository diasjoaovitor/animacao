import java.awt.geom.Ellipse2D;

public class Circle extends Shape {
    public Circle(int x, int y) {
        super(x, y);
    }

    @Override
    protected java.awt.Shape outline() {
        return new Ellipse2D.Double(x - size, y - size, size * 2, size * 2);
    }

    public boolean collidesWith(Circle other) {
        return Math.hypot(other.x - x, other.y - y) <= size + other.size;
    }
}
