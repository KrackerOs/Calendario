import java.awt.*;
import javax.swing.*;
public class CalculadoraGUI extends JFrame {
    private JTextField visor;

    public CalculadoraGUI() {
        setTitle("Calculadora Java");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        visor = new JTextField();
        add(visor, BorderLayout.NORTH);

        JPanel painelBotoes = new JPanel();
        painelBotoes.setLayout(new GridLayout(4, 4));
        // Adicionar botões (1-9, +, -, etc.) aqui
        
        add(painelBotoes, BorderLayout.CENTER);
    }
}
