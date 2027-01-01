import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Window extends JFrame {
    private static final String INSTRUCTIONS = """
        Clique na janela para criar uma forma.
        c: círculo (padrão)
        s: quadrado
        t: triângulo
        p: inicia ou pausa a animação
        a: ativa ou desativa o antialiasing""";

    public Window() {
        super("Animação");
        add(new AnimationPanel());
        setSize(720, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        System.out.println(INSTRUCTIONS);
        SwingUtilities.invokeLater(() -> new Window().setVisible(true));
    }
}
