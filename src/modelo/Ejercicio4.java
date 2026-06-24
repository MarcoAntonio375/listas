/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author LENOVO
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Character> caracteres = new ArrayList<>();

        System.out.println("Ingrese una oración:");
        String oracion = sc.nextLine();

        int vocales = 0;
        int consonantes = 0;
        int espacios = 0;

        for (int i = 0; i < oracion.length(); i++) {

            char letra = Character.toLowerCase(oracion.charAt(i));

            caracteres.add(letra);

            if (letra == 'a' || letra == 'e' || letra == 'i'
                    || letra == 'o' || letra == 'u') {

                vocales++;

            } else if (letra == ' ') {

                espacios++;

            } else if (Character.isLetter(letra)) {

                consonantes++;
            }
        }

        System.out.println("Vocales: " + vocales);
        System.out.println("Consonantes: " + consonantes);
        System.out.println("Espacios: " + espacios);
    }
}
