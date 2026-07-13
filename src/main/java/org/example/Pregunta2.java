package org.example;

import java.util.Scanner;

public class Pregunta2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa el numero del mes (1-12)");
        int mes = sc.nextInt();
        if (mes >= 1 && mes <= 3) {
            System.out.println("El mes es del T1 (enero-marzo)");
        } else if (mes >= 4 && mes <= 6) {
            System.out.println("El mes es del T2 (abril-junio)");
        } else if (mes >= 7 && mes <= 9) {
            System.out.println("El mes es del T3 (julio-septiembre)");
        } else if (mes >= 10 && mes <= 12) {
            System.out.println("El mes es del T4 (octubre-diciembre)");
        }
        sc.close();
    }
}

