package Excepciones;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VentanaExcepciones extends JFrame {
    private JTextArea areaTexto;
    private JButton botonEjecutar;

    public VentanaExcepciones() {
        setTitle("Prueba de Excepciones");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        add(new JScrollPane(areaTexto), BorderLayout.CENTER);

        botonEjecutar = new JButton("Ejecutar Programa");
        add(botonEjecutar, BorderLayout.SOUTH);

        botonEjecutar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String resultado = PruebaExcepciones.ejecutar();
                areaTexto.setText(resultado);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaExcepciones ventana = new VentanaExcepciones();
            ventana.setVisible(true);
        });
    }
}
