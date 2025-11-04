package Ejercicio_pagina_427.src;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class VentanaPrincipal extends JFrame implements ActionListener {

    private JTextField txtNombre;
    private JLabel lblNombre;
    private JButton btnTerminar;
    private LeerArchivo lector;
    private JTextArea textArea;
    private JScrollPane scrollPane;

    public VentanaPrincipal() {
        inicio();
        setTitle("Lector de archivos");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void inicio() {
        Container contenedor = getContentPane();
        contenedor.setLayout(null);

        lblNombre = new JLabel("Direccion del archivo:");
        lblNombre.setBounds(10, 20, 200, 25);
        contenedor.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(200, 20, 200, 25);
        contenedor.add(txtNombre);

        btnTerminar = new JButton("Buscar");
        btnTerminar.setBounds(100, 60, 100, 25);
        contenedor.add(btnTerminar);
        
        textArea = new JTextArea();
        textArea.setText("Esperando un archivo...");

        // Optional: wrap lines so they don't go off-screen horizontally
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        // Put the text area inside a scroll pane
        scrollPane = new JScrollPane(textArea);
        scrollPane.setBounds(10, 100, 465, 350);

        contenedor.add(scrollPane);
        btnTerminar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        lector = new LeerArchivo();
        lector.Leer(txtNombre.getText());
        textArea.setText(lector.file);
    }
}

