package Ejercicio_pagina_427.src;
import java.io.*;

public class LeerArchivo {
    public String file;

    public void Leer(String direccionArchivo){
        
        FileInputStream archivo;
        InputStreamReader conversor;
        BufferedReader filtro;
        String linea;
        
        try{
            archivo = new FileInputStream(direccionArchivo);
            conversor = new InputStreamReader(archivo);
            filtro = new BufferedReader(conversor);
            linea = filtro.readLine();
            
            while(linea!= null){
                file += linea + "\n";
                linea = filtro.readLine();
            }
            filtro.close();
            System.out.println(file);
        } catch (IOException e){
            file = "Error al leer el archivo \nRevisa la direccion.";
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
        
    }

}
