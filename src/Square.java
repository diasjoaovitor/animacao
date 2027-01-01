import java.awt.Rectangle;

public class Square extends Shape {
    public Square(int x, int y) {
        super(x, y);
    }

    @Override
    protected java.awt.Shape outline() {
        return new Rectangle(x - size, y - size, size * 2, size * 2);
    }
}
