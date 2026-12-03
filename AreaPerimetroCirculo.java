/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.areaperimetrocirculo;

import java.util.Scanner;

public class AreaPerimetroCirculo {

    public static double area(double radio) {
        return Math.PI * radio * radio;
    }

    public static double perimetro(double radio) {
        return 2 * Math.PI * radio;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingresa el radio del circulo: ");
        double radio = entrada.nextDouble();

        System.out.println("Area: " + area(radio));
        System.out.println("Perimetro: " + perimetro(radio));
    }
}