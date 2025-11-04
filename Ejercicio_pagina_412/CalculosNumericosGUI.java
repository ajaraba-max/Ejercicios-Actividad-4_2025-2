package Ejercicio_pagina_412;

import javax.swing.*;
import java.awt.event.*;

public class CalculosNumericosGUI extends JFrame {
    private JTextField txtValor;
    private JButton btnLog, btnRaiz;
    private JLabel lblResultado;

    public CalculosNumericosGUI() {
        setTitle("Cálculos Numéricos");
        setSize(400, 200);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel lblValor = new JLabel("Valor numérico:");
        lblValor.setBounds(30, 20, 120, 25);
        add(lblValor);

        txtValor = new JTextField();
        txtValor.setBounds(150, 20, 200, 25);
        add(txtValor);

        btnLog = new JButton("Logaritmo Neperiano");
        btnLog.setBounds(30, 60, 170, 30);
        add(btnLog);

        btnRaiz = new JButton("Raíz Cuadrada");
        btnRaiz.setBounds(210, 60, 140, 30);
        add(btnRaiz);

        lblResultado = new JLabel("Resultado:");
        lblResultado.setBounds(30, 110, 340, 25);
        add(lblResultado);

        btnLog.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double valor = Double.parseDouble(txtValor.getText().trim());
                    if (valor < 0) {
                        throw new ArithmeticException("El valor debe ser positivo.");
                    }
                    double resultado = Math.log(valor);
                    lblResultado.setText("Resultado Logaritmo: " + resultado);
                } catch (NumberFormatException ex) {
                    lblResultado.setText("Error: el valor debe ser numérico.");
                } catch (ArithmeticException ex) {
                    lblResultado.setText("Error: " + ex.getMessage());
                }
            }
        });

        // Acción para Raíz Cuadrada
        btnRaiz.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double valor = Double.parseDouble(txtValor.getText().trim());
                    if (valor < 0) {
                        throw new ArithmeticException("El valor debe ser positivo.");
                    }
                    double resultado = Math.sqrt(valor);
                    lblResultado.setText("Resultado Raíz Cuadrada: " + resultado);
                } catch (NumberFormatException ex) {
                    lblResultado.setText("Error: el valor debe ser numérico.");
                } catch (ArithmeticException ex) {
                    lblResultado.setText("Error: " + ex.getMessage());
                }
            }
        });
    }

    public static void main(String[] args) {
        new CalculosNumericosGUI().setVisible(true);
    }
}
