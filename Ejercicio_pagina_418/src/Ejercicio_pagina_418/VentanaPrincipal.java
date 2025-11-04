package src.Ejercicio_pagina_418;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class VentanaPrincipal extends JFrame implements ActionListener {
    
    private Container contenedor;
    private JLabel titulo, lblNombre, lblUniversidad, lblLenguaje;
    private JTextField txtNombre, txtUniversidad, txtLenguaje;
    private JButton btnAgregar;

    public Equipo equipo;

    VentanaPrincipal(){
        inicio();
        setTitle("Maraton de programacion");
        setSize(450,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void inicio(){
        contenedor = getContentPane();
        contenedor.setLayout(null);

        titulo = new JLabel("Maraton de programacion");
        titulo.setBounds(150, 30, 200, 30);
        contenedor.add(titulo);

        lblNombre = new JLabel("Nombre del equipo:");
        lblNombre.setBounds(50, 100, 150, 25);
        contenedor.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(200, 100, 150, 25);
        contenedor.add(txtNombre);

        lblUniversidad = new JLabel("Universidad:");
        lblUniversidad.setBounds(50, 150, 150, 25);
        contenedor.add(lblUniversidad);

        txtUniversidad = new JTextField();
        txtUniversidad.setBounds(200, 150, 150, 25);   
        contenedor.add(txtUniversidad);

        lblLenguaje = new JLabel("Lenguaje:");
        lblLenguaje.setBounds(50, 200, 150, 25);
        contenedor.add(lblLenguaje);

        txtLenguaje = new JTextField();
        txtLenguaje.setBounds(200, 200, 150, 25);  
        contenedor.add(txtLenguaje);

        btnAgregar = new JButton("Agregar Programador");
        btnAgregar.setBounds(120, 280, 200, 30);
        btnAgregar.addActionListener(this);
        contenedor.add(btnAgregar);

    }

    @Override

    public void actionPerformed(ActionEvent e) {

        String nombre, universidad, lenguaje;

        try{
            nombre = txtNombre.getText();
            universidad = txtUniversidad.getText();
            lenguaje = txtLenguaje.getText();
            Equipo.validarCampo(nombre);
            Equipo.validarCampo(universidad);
            Equipo.validarCampo(lenguaje);
            equipo = new Equipo(nombre, universidad, lenguaje);
            
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex, "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        VentanaProgramador ventanaProgramador = new VentanaProgramador(equipo);
        ventanaProgramador.setVisible(true);
        this.setVisible(false);    
    }
}



