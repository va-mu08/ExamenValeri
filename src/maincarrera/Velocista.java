/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maincarrera;

/**
 *
 * @author Produccion
 */
public class Velocista extends Ciclista{

    private final int velocidadMaxima;
    

    public Velocista(String nombre, int numero, int velocidadMaxima) {
        super(nombre, numero);
        this.velocidadMaxima = velocidadMaxima;
    }

    @Override
    public double calcularRendimiento() {
        return (velocidadMaxima / 50.0) * 100;
    }

    public void esprintar() {
        System.out.println(getNombre() + " está realizando su velocidad!");
    
   
    
    
   
    
}
}
