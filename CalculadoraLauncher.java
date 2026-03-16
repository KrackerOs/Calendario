public class CalculadoraLauncher {
    public static void main(String[] args) {
        // Inicializa a interface gráfica na thread de eventos
        javax.swing.SwingUtilities.invokeLater(() -> {
            new CalculadoraGUI().setVisible(true);
        });
    }
}
