/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maincarrera;

/**
 *
 * @author Produccion
 */
public class Contrarrelojista extends Ciclista {
    private double aerodinamica;

    public Contrarrelojista(String nombre, int numero, double aerodinamica) {
        super(nombre, numero);
        this.aerodinamica = aerodinamica;
    }

    @Override
    public double calcularRendimiento() {
        return aerodinamica * 100;
    }

    public void mantenerRitmo() {
        System.out.println(getNombre() + " Ritmo Constante !");
    }
}

