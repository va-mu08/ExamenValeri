/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maincarrera;

/**
 *
 * @author Produccion
 */
public abstract class Ciclista {
    
    private String nombre;
    private int numero;
    private int tiempoAcumulado;

    public Ciclista(String nombre, int numero) {
        this.nombre = nombre;
        this.numero = numero;
        this.tiempoAcumulado = 0;
    }

    public String getNombre() { return nombre; }
    public int getNumero() { return numero; }
    public int getTiempoAcumulado() { return tiempoAcumulado; }

    public void setTiempoAcumulado(int tiempoAcumulado) {
        if (tiempoAcumulado >= 0) {
            this.tiempoAcumulado = tiempoAcumulado;
        }
    }

    public void acumularTiempo(int minutos) {
        if (minutos > 0) {
            this.tiempoAcumulado += minutos;
        }
    }

    public abstract double calcularRendimiento();

    public void mostrarInfo() {
        System.out.println(nombre + " - #" + numero + " - Tiempo: " + tiempoAcumulado + " min");
    }
}

