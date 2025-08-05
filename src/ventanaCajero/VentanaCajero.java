package ventanaCajero;

import cajero.Cajero;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class VentanaCajero extends JFrame {
    private JComboBox<Integer> comboMontos;
    private JComboBox<String> comboTipoCuenta;
    private JButton btnExtraer;
    private JLabel etiquetaResultado;
    private Cajero cajero;

    public VentanaCajero() {
        setTitle("Cajero Automatico");
        setSize(400, 200);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cajero = new Cajero(3000);
        comboMontos = new JComboBox<>();

        for(int i = 0; i < 500 ; i= i +50){
            comboMontos.addItem(i);
        }
        comboMontos.setBounds(20,20,100,25);
        add(comboMontos);

        comboTipoCuenta = new JComboBox<>();
        comboTipoCuenta.addItem("Caja de Ahorro");
        comboTipoCuenta.addItem("Cuenta Corriente");
        comboTipoCuenta.setBounds(140,20,150,25);
        add(comboTipoCuenta);

        btnExtraer = new JButton("Extraer");
        btnExtraer.setBounds(300, 20, 80, 25);
        add(btnExtraer);

        etiquetaResultado = new JLabel("Resultado");
        etiquetaResultado.setBounds(20, 60, 300, 25);
        add(etiquetaResultado);

        btnExtraer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int monto =(int) comboMontos.getSelectedItem();
                String tipoCuenta = (String) comboTipoCuenta.getSelectedItem();
                String resultado = cajero.extraerDinero(monto, tipoCuenta);
                etiquetaResultado.setText(resultado);
            }
        });

    }
}
