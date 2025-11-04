package Excepciones;

public class PruebaExcepciones {
    public static String ejecutar() {
        StringBuilder salida = new StringBuilder();

        try {
            salida.append("Ingresando al primer try\n");
            double cociente = 10000 / 0;
            salida.append("Después de la división\n");
        } catch (ArithmeticException e) {
            salida.append("División por cero\n");
        } finally {
            salida.append("Ingresando al primer finally\n");
        }

        try {
            salida.append("Ingresando al segundo try\n");
            Object objeto = null;
            objeto.toString();
            salida.append("Imprimiendo objeto\n");
        } catch (ArithmeticException e) {
            salida.append("División por cero\n");
        } catch (Exception e) {
            salida.append("Ocurrió una excepción\n");
        } finally {
            salida.append("Ingresando al segundo finally\n");
        }

        return salida.toString();
    }
}
