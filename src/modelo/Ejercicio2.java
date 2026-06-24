/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author LENOVO
 */
public class Ejercicio2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Double> lista1 = new ArrayList<>();
        ArrayList<Double> lista2 = new ArrayList<>();

        System.out.println("Ingrese 5 numeros a la primer lista:");
        for (int i = 0; i < 5; i++) {
            lista1.add(sc.nextDouble());
        }

        System.out.println("Ingrese 5 numeros a la segunda lista:");
        for (int i = 0; i < 5; i++) {
            lista2.add(sc.nextDouble());
        }

        System.out.println("Multiplicaciones:");

        for (int i = 0; i < 5; i++) {
            double resultado = lista1.get(i) * lista2.get(4 - i);

            System.out.println(
                lista1.get(i) + " x " +
                lista2.get(4 - i) + " = " +
                resultado
            );
        }
    }
}