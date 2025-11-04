package src.Ejercicio_pagina_418;


public class Equipo {
    String nombre;
    String universidad;
    String lenguaje;
    Programador[] programadores;
    int size;

    Equipo(String nombre, String universidad, String lenguaje){
        this.nombre = nombre;
        this.universidad = universidad;
        this.lenguaje = lenguaje;
        this.size = 0;
        this.programadores = new Programador[3];
    }

    boolean estaLleno(){
        return this.size == this.programadores.length;
    }

    void agregarProgramador(Programador p) throws Exception{
        if (estaLleno()){
            throw new Exception("El equipo ya esta lleno");
        }
        this.programadores[this.size] = p;
        this.size += 1;
    }

    static void validarCampo(String campo) throws Exception{
        for(int i = 0; i < campo.length(); i++){
            char c = campo.charAt(i);
            if(Character.isDigit(c)){
                throw new Exception("El campo no debe contener numeros");
            }
            else if(campo.length() > 20){
                throw new Exception("El campo no debe tener mas de 20 caracteres");
            }
            else if(campo.isEmpty()){
                throw new Exception("El campo no puede estar vacio");
            }
        }
    }

}