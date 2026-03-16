import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculadoraLauncher {

    private JFrame frame;
    private JTextField display;
    private double num1 = 0, num2 = 0, result = 0;
    private char operator;

    public CalculadoraLauncher() {
        createAndShowGUI();
    }

    private void createAndShowGUI() {
        frame = new JFrame("Calculadora Java");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 400);
        frame.setLayout(new BorderLayout());

        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setEditable(false);
        frame.add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4));

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "C", "0", "=", "+"
        };

        for (String label : buttons) {
            JButton button = new JButton(label);
            button.setFont(new Font("Arial", Font.BOLD, 18));
            button.addActionListener(new ButtonClickListener());
            panel.add(button);
        }

        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    private class ButtonClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();

            if (command.charAt(0) == 'C') {
                display.setText("");
                num1 = num2 = result = 0;
            } else if (command.charAt(0) == '=') {
                num2 = Double.parseDouble(display.getText());
                switch (operator) {
                    case '+': result = num1 + num2; break;
                    case '-': result = num1 - num2; break;
                    case '*': result = num1 * num2; break;
                    case '/': result = num1 / num2; break;
                }
                display.setText(String.valueOf(result));
            } else if (command.charAt(0) == '+' || command.charAt(0) == '-' || 
                       command.charAt(0) == '*' || command.charAt(0) == '/') {
                num1 = Double.parseDouble(display.getText());
                operator = command.charAt(0);
                display.setText("");
            } else {
                display.setText(display.getText() + command);
            }
        }
    }

    // --- LAUNCHER (MÉTODO MAIN) ---
    public static void main(String[] args) {
        // Executa a GUI na thread de eventos do Swing para segurança
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new CalculadoraLauncher();
            }
        });
    }
}
