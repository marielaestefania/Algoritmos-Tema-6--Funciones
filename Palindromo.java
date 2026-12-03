/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.palindromo;

import java.util.Scanner;

public class Palindromo {

    public static boolean esPalindromo(String texto) {
        texto = texto.toLowerCase().replace(" ", "");
        String invertido = "";

        for (int i = texto.length() - 1; i >= 0; i--) {
            invertido = invertido + texto.charAt(i);
        }

        return texto.equals(invertido);
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingresa una cadena de texto: ");
        String texto = entrada.nextLine();

        if (esPalindromo(texto)) {
            System.out.println("Es un palíndromo");
        } else {
            System.out.println("No es palíndromo");
        }
    }
}
