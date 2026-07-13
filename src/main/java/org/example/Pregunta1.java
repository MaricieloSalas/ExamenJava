package org.example;
public class Pregunta1 {
    public static void main(String[] args) {
        String numeroStr = "111";
        try {
            int numero = Integer.parseInt(numeroStr);
            System.out.println("El número convertido " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Error:El texto ingresado no es un entero");
        }
    }
}
