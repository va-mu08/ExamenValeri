/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maincarrera;

/**
 *
 * @author Produccion
 */
public class Escalador extends Ciclista {
     private int resistenciaMontana;

    public Escalador(String nombre, int numero, int resistenciaMontana) {
        super(nombre, numero);
        this.resistenciaMontana = resistenciaMontana;
    }

    @Override
    public double calcularRendimiento() {
        return (resistenciaMontana / 10.0) * 100;
    }

    public void escalar() {
        System.out.println(getNombre() + " está escalando la montaña!");
    }
}
