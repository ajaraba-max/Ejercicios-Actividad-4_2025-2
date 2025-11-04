package Ejercicio_pagina_412;
import java.util.*;

public class CalculosNumericos {

    static void calcularLogaritmoNeperiano(double valor) {
        try {
            if (valor < 0) {
            throw new ArithmeticException("El valor debe ser un número positivo");
            }
            double resultado = Math.log(valor);
            System.out.println("Resultado = " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("El valor debe ser un número positivo para calcular el logaritmo");
        } catch (InputMismatchException e) {
            System.out.println("El valor debe ser numérico para calcular el logaritmo");
        }
    }

    static void calcularRaízCuadrada(double valor) {
        try {
            if (valor < 0) {
                throw new ArithmeticException("El valor debe ser un número positivo");
            }
            double resultado = Math.sqrt(valor);
            System.out.println("Resultado = " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("El valor debe ser un número positivo para calcular la raíz cuadrada");
        } catch (InputMismatchException e) {
            System.out.println("El valor debe ser numérico para calcular la raíz cuadrada");
        }
    }

    public static void main(String args[]) {
        System.out.print("Valor numérico = ");
        Scanner teclado = new Scanner(System.in);
        double valor = teclado.nextDouble();
        calcularLogaritmoNeperiano(valor);
        calcularRaízCuadrada(valor);
        teclado.close();
    }
}