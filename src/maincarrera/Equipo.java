/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maincarrera;
import java.util.ArrayList;
/**
 *
 * @author Produccion
 */
public class Equipo {
    private String nombre;
    private ArrayList<Ciclista> ciclistas;

    public Equipo(String nombre) {
        this.nombre = nombre;
        this.ciclistas = new ArrayList<>();
    }

    public void agregarCiclista(Ciclista c) {
        ciclistas.add(c);
    }

    public void mostrarEquipo() {
        System.out.println("Equipo: " + nombre);
        for (Ciclista c : ciclistas) {
            c.mostrarInfo();
        }
    }

    public double calcularTiempoTotalEquipo() {
        double total = 0;
        for (Ciclista c : ciclistas) {
            total += c.getTiempoAcumulado();
        }
        return total;
    }

    public String getNombre() { return nombre; }
    public ArrayList<Ciclista> getCiclistas() { return ciclistas; }

    }

