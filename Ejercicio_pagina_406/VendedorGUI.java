package Ejercicio_pagina_406;

import javax.swing.*;
import java.awt.event.*;

public class VendedorGUI extends JFrame {
    private JTextField txtNombre, txtApellidos, txtEdad;
    private JButton btnRegistrar;
    private JTextArea txtResultado;

    public VendedorGUI() {
        setTitle("Registro de Vendedor");
        setSize(400, 300);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 30, 100, 25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(130, 30, 200, 25);
        add(txtNombre);

        JLabel lblApellidos = new JLabel("Apellidos:");
        lblApellidos.setBounds(30, 70, 100, 25);
        add(lblApellidos);

        txtApellidos = new JTextField();
        txtApellidos.setBounds(130, 70, 200, 25);
        add(txtApellidos);

        JLabel lblEdad = new JLabel("Edad:");
        lblEdad.setBounds(30, 110, 100, 25);
        add(lblEdad);

        txtEdad = new JTextField();
        txtEdad.setBounds(130, 110, 200, 25);
        add(txtEdad);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(130, 150, 120, 30);
        add(btnRegistrar);

        txtResultado = new JTextArea();
        txtResultado.setEditable(false);
        txtResultado.setBounds(30, 200, 320, 50);
        add(txtResultado);

        btnRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String nombre = txtNombre.getText().trim();
                    String apellidos = txtApellidos.getText().trim();
                    int edad = Integer.parseInt(txtEdad.getText().trim());

                    Vendedor vendedor = new Vendedor(nombre, apellidos);
                    vendedor.verificarEdad(edad);

                    txtResultado.setText("Nombre: " + vendedor.nombre +
                            "\nApellidos: " + vendedor.apellidos +
                            "\nEdad: " + vendedor.edad);

                } catch (NumberFormatException ex) {
                    txtResultado.setText("Error: la edad debe ser un número válido.");
                } catch (IllegalArgumentException ex) {
                    txtResultado.setText("Error: " + ex.getMessage());
                }
            }
        });
    }

    public static void main(String[] args) {
        new VendedorGUI().setVisible(true);
    }
}

class Vendedor {
    String nombre;
    String apellidos;
    int edad;

    Vendedor(String nombre, String apellidos) {
        this.nombre = nombre;
        this.apellidos = apellidos;
    }

    void verificarEdad(int edad) {
        if (edad < 18 && edad >= 0) {
            throw new IllegalArgumentException("El vendedor debe ser mayor de 18 años.");
        }
        if (edad >= 0 && edad < 120) {
            this.edad = edad;
        } else {
            throw new IllegalArgumentException("La edad no puede ser negativa ni mayor a 120.");
        }
    }
}