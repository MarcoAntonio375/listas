/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import javax.swing.JOptionPane;

/**
 *
 * @author LENOVO
 */
public class Main {
    public static void main(String[] args) {
        
        int[] list1= new int[501];
        int n=0;
        for (int i = 0; i <= 500; i++) {
            list1[n]=i*2;        
            n++;
        }
        for (int i = 0; i <= list1.length; i++) {
            //System.out.println(list1[i]);
        
        }
        //EJERCICIO 2
        
        int[] lista1 = new int[10];
        int[] list2 = new int[10];
        int[] list3 = new int[10];

        for (int i = 0; i < 10; i++) {
            String input = JOptionPane.showInputDialog("Ingrese un numero:");
            lista1[i] = Integer.parseInt(input);

            String input2 = JOptionPane.showInputDialog("Ingrese un numero:");
            list2[i] = Integer.parseInt(input2);

            list3[i] = lista1[i] * list2[i];
            System.out.println("Primer digito: " + lista1[i]+ "\n"+"Segundo digito: " + list2[i]+ "\n"+"Resultado: " + list3[i]);
        }
        
        }
    }
    //mediante listas solucione:
//Haga que el usuario ingrese un numero y compruebe si ese numero se encuentra en la lista de numeros primos e imprima el mensaje es primo o no es primo
//cree 2 listas de numeros decimales y multiplicarlos: la primera posicion de la lista 1 y la ultima posicion de la lista 2
//Ingresar una oracion y cada caracter de la oracion ocupara una poscion de la lista y contar cuantas 
//crear una lista de personas y una lista de libros y relacionar cada persona con almenos 3 libros se requiere saber que persona leyo que libros