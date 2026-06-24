/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.ejercicio3;

/**
 *
 * @author LENOVO
 */
import java.util.ArrayList;

public class Persona {

    String nombre;
    ArrayList<Libro> libros;

    public Persona(String nombre) {
        this.nombre = nombre;
        libros = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }
}