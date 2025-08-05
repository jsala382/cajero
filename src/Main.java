import ventanaCajero.VentanaCajero;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->{
            new VentanaCajero().setVisible(true);
        });
    }
}