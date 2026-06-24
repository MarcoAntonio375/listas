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
import javax.swing.JOptionPane;

public class Ejercicio1 {

    public static void main(String[] args) {

        ArrayList<Integer> primos = new ArrayList<>();

        primos.add(2);
        primos.add(3);
        primos.add(5);
        primos.add(7);
        primos.add(11);
        primos.add(13);
        primos.add(17);
        primos.add(19);
        primos.add(23);
        primos.add(29);

        int numero = Integer.parseInt(
                JOptionPane.showInputDialog("Ingrese un número"));

        boolean encontrado = false;

        for (int i = 0; i < primos.size(); i++) {
            if (numero == primos.get(i)) {
                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            JOptionPane.showMessageDialog(null,
                    numero + " es un número primo");
        } else {
            JOptionPane.showMessageDialog(null,
                    numero + " no es un número primo");
        }
    }
}
