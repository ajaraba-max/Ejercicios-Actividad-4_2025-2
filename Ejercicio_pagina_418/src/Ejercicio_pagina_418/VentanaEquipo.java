package src.Ejercicio_pagina_418;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class VentanaEquipo extends JFrame implements ActionListener {
    private Container contenedor;
    private JLabel titulo;
    private JButton btnAgregar;

    VentanaEquipo(){
        inicio();
        setTitle("Maraton de programacion");
        setSize(500,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void inicio(){
        contenedor = getContentPane();
        contenedor.setLayout(null);

        titulo = new JLabel("Maraton de programacion");
        titulo.setBounds(150, 30, 200, 30);
        contenedor.add(titulo);

        btnAgregar = new JButton("Agregar Programador");
        btnAgregar.setBounds(150, 100, 200, 30);
        btnAgregar.addActionListener(this);
        contenedor.add(btnAgregar);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btnAgregar){
            // Acción al presionar el botón Agregar Programador
        }
    }
}