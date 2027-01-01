import java.awt.Color;
import java.awt.Graphics2D;
import java.util.concurrent.ThreadLocalRandom;

/** Forma com centro, tamanho, cor e velocidade próprios. */
public abstract class Shape {
    private static final int MIN_SIZE = 25;
    private static final int MAX_SIZE = 75;
    private static final int MIN_SPEED = 5;
    private static final int MAX_SPEED = 20;

    /** Distância do centro até a borda. */
    protected final int size;
    protected int x;
    protected int y;

    private final Color color;
    private int speedX;
    private int speedY;

    protected Shape(int x, int y) {
        this.x = x;
        this.y = y;
        this.size = random(MIN_SIZE, MAX_SIZE);
        this.color = new Color(random(0, 256), random(0, 256), random(0, 256));
        this.speedX = randomSpeed();
        this.speedY = randomSpeed();
    }

    /** Contorno da forma na posição atual. */
    protected abstract java.awt.Shape outline();

    public void draw(Graphics2D g) {
        java.awt.Shape outline = outline();

        g.setColor(color);
        g.fill(outline);
        g.setColor(Color.BLACK);
        g.draw(outline);
    }

    /** Avança um quadro e volta para dentro da área ao tocar uma borda. */
    public void move(int width, int height) {
        speedX = bounce(x, speedX, width);
        speedY = bounce(y, speedY, height);
        x += speedX;
        y += speedY;
    }

    /** Sorteia novas velocidades que afastam as duas formas. */
    protected void repel(Shape other) {
        int directionX = x < other.x ? -1 : 1;
        int directionY = y < other.y ? -1 : 1;

        speedX = directionX * randomSpeed();
        speedY = directionY * randomSpeed();
        other.speedX = -directionX * randomSpeed();
        other.speedY = -directionY * randomSpeed();
    }

    // Define o sentido em vez de só invertê-lo: uma forma que ainda está sobre
    // a borda no quadro seguinte ficaria presa, trocando de sentido sem parar.
    private int bounce(int position, int speed, int limit) {
        if (position - size <= 0) {
            return Math.abs(speed);
        }
        if (position + size >= limit) {
            return -Math.abs(speed);
        }
        return speed;
    }

    private static int randomSpeed() {
        return random(MIN_SPEED, MAX_SPEED);
    }

    private static int random(int min, int max) {
        return ThreadLocalRandom.current().nextInt(min, max);
    }
}
