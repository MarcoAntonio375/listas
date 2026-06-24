/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.ejercicio3;

/**
 *
 * @author LENOVO
 */
public class Ejercicio3 {
    public static void main(String[] args) {

        Persona p1 = new Persona("Juan");
        Persona p2 = new Persona("Ana");

        Libro l1 = new Libro("Don Quijote");
        Libro l2 = new Libro("Cien años de soledad");
        Libro l3 = new Libro("La Odisea");
        Libro l4 = new Libro("El Principito");
        Libro l5 = new Libro("Dracula");
        Libro l6 = new Libro("Hamlet");

        p1.agregarLibro(l1);
        p1.agregarLibro(l2);
        p1.agregarLibro(l3);

        p2.agregarLibro(l4);
        p2.agregarLibro(l5);
        p2.agregarLibro(l6);

        Persona[] personas = {p1, p2};

        for (Persona persona : personas) {
            System.out.println(persona.nombre + " lee:");

            for (Libro libro : persona.libros) {
                System.out.println("- " + libro.titulo);
            }

            System.out.println();
        }
    }
}

