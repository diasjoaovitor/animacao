import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import javax.swing.JPanel;
import javax.swing.Timer;

/** Área de desenho: cria as formas, anima e trata o mouse e o teclado. */
public class AnimationPanel extends JPanel {
    private static final int FPS = 20;

    private final List<Shape> shapes = new ArrayList<>();
    private final Timer timer = new Timer(1000 / FPS, event -> nextFrame());

    private BiFunction<Integer, Integer, Shape> newShape = Circle::new;
    private boolean antialiasing = false;

    public AnimationPanel() {
        setBackground(Color.WHITE);
        setFocusable(true);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent event) {
                shapes.add(newShape.apply(event.getX(), event.getY()));
                repaint();
            }
        });

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent event) {
                handleKey(event.getKeyCode());
            }
        });
    }

    private void handleKey(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_C -> newShape = Circle::new;
            case KeyEvent.VK_S -> newShape = Square::new;
            case KeyEvent.VK_T -> newShape = Triangle::new;
            case KeyEvent.VK_P -> toggleAnimation();
            case KeyEvent.VK_A -> toggleAntialiasing();
            default -> { }
        }
    }

    private void toggleAnimation() {
        if (timer.isRunning()) {
            timer.stop();
        } else {
            timer.start();
        }
    }

    private void toggleAntialiasing() {
        antialiasing = !antialiasing;
        System.out.println("Antialiasing " + (antialiasing ? "ativado" : "desativado"));
        repaint();
    }

    private void nextFrame() {
        for (Shape shape : shapes) {
            shape.move(getWidth(), getHeight());
        }
        handleCollisions();
        repaint();
    }

    /** Compara cada par de círculos uma única vez. */
    private void handleCollisions() {
        List<Circle> circles = shapes.stream()
            .filter(Circle.class::isInstance)
            .map(Circle.class::cast)
            .toList();

        for (int i = 0; i < circles.size(); i++) {
            for (int j = i + 1; j < circles.size(); j++) {
                if (circles.get(i).collidesWith(circles.get(j))) {
                    circles.get(i).repel(circles.get(j));
                }
            }
        }
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);

        Graphics2D g = (Graphics2D) graphics;
        g.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            antialiasing ? RenderingHints.VALUE_ANTIALIAS_ON : RenderingHints.VALUE_ANTIALIAS_OFF
        );

        for (Shape shape : shapes) {
            shape.draw(g);
        }
    }
}
