/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.verificaedad;

import java.util.Scanner;

public class VerificaEdad {

    public static boolean puedeVotar(int edad) {
        return edad >= 18;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingresa tu edad: ");
        int edad = entrada.nextInt();

        if (puedeVotar(edad)) {
            System.out.println("Puedes votar");
        } else {
            System.out.println("No puedes votar");
        }
    }
}
