package src.Ejercicio_pagina_418;

import java.awt.*;
import javax.swing.*;

public class VentanaFinal extends JFrame{
    
    private Container contenedor;
    private JLabel titulo, lblNombre, lblUniversidad, lblLenguaje, lblProgramadores;
    public Equipo equipo;

    VentanaFinal(Equipo equipo){
        this.equipo = equipo;
        inicio();
        setTitle("Maraton de programacion");
        setSize(350,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
    }

    private void inicio(){
        contenedor = getContentPane();
        contenedor.setLayout(null);

        titulo = new JLabel("Maraton de programacion");
        titulo.setBounds(100, 30, 200, 30);
        contenedor.add(titulo);

        lblNombre = new JLabel("Nombre del equipo:");
        lblNombre.setBounds(50, 100, 150, 25);
        contenedor.add(lblNombre);

        lblNombre = new JLabel(equipo.nombre);
        lblNombre.setBounds(200, 100, 150, 25);
        contenedor.add(lblNombre);


        lblUniversidad = new JLabel("Universidad:");
        lblUniversidad.setBounds(50, 150, 150, 25);
        contenedor.add(lblUniversidad);

        lblUniversidad = new JLabel(equipo.universidad);
        lblUniversidad.setBounds(200, 150, 150, 25);   
        contenedor.add(lblUniversidad);

        lblLenguaje = new JLabel("Lenguaje:");
        lblLenguaje.setBounds(50, 200, 150, 25);
        contenedor.add(lblLenguaje);

        lblLenguaje = new JLabel(equipo.lenguaje);
        lblLenguaje.setBounds(200, 200, 150, 25);  
        contenedor.add(lblLenguaje);

        for(int i = 0; i < equipo.size; i++){
            lblProgramadores = new JLabel("Programador " + (i+1) + ": " + equipo.programadores[i].nombre + " " + equipo.programadores[i].apellido);
            lblProgramadores.setBounds(50, 250 + (i * 30), 300, 25);
            contenedor.add(lblProgramadores);
        }

    }

}

