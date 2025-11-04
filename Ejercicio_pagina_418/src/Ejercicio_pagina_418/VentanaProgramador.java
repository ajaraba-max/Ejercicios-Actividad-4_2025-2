package src.Ejercicio_pagina_418;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class VentanaProgramador extends JFrame implements ActionListener {

    private JTextField txtNombre, txtApellido;
    private JLabel lblNombre, lblApellido;
    private JButton btnGuardar, btnTerminar;
    public Equipo equipo;
    public Programador programador;

    public VentanaProgramador(Equipo equipo) {
        this.equipo = equipo;
        inicio();
        setTitle("Agregar Programador");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void inicio() {
        Container contenedor = getContentPane();
        contenedor.setLayout(null);

        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(10, 20, 80, 25);
        contenedor.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(100, 20, 150, 25);
        contenedor.add(txtNombre);

        lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(10, 60, 80, 25);
        contenedor.add(lblApellido);

        txtApellido = new JTextField();
        txtApellido.setBounds(100, 60, 150, 25);
        contenedor.add(txtApellido);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(10, 100, 100, 25);
        contenedor.add(btnGuardar);

        btnTerminar = new JButton("Terminar");
        btnTerminar.setBounds(120, 100, 100, 25);
        contenedor.add(btnTerminar);

        btnGuardar.addActionListener(this);
        btnTerminar.addActionListener(this);
    }

    private void cerrrar() {
        VentanaFinal ventanaFinal = new VentanaFinal(equipo);
        ventanaFinal.setVisible(true);
        this.setVisible(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnTerminar) {
            cerrrar();
        } else if (e.getSource() == btnGuardar) {
            try {
                String nombre = txtNombre.getText();
                String apellido = txtApellido.getText();

                Equipo.validarCampo(nombre);
                Equipo.validarCampo(apellido);
                equipo.estaLleno();

                programador = new Programador(nombre, apellido);
                equipo.agregarProgramador(programador);

                JOptionPane.showMessageDialog(null, "Programador agregado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);

                txtNombre.setText("");
                txtApellido.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}

