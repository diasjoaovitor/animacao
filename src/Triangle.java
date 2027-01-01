import java.awt.Polygon;

public class Triangle extends Shape {
    public Triangle(int x, int y) {
        super(x, y);
    }

    @Override
    protected java.awt.Shape outline() {
        int[] xPoints = {x - size, x, x + size};
        int[] yPoints = {y + size, y - size, y + size};

        return new Polygon(xPoints, yPoints, 3);
    }
}
