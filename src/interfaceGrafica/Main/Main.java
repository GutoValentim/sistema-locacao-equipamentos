package interfaceGrafica.Main;

import javax.swing.SwingUtilities;

import interfaceGrafica.Janelas.JanelaPrincipal;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(JanelaPrincipal::new);
    }
}
