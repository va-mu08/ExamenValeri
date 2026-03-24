/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maincarrera;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Random;

public class Carrera {
    
 private String nombre;
    private ArrayList<Equipo> equipos;
    private int distancia;

    public Carrera(String nombre, int distancia) {
        this.nombre = nombre;
        this.distancia = distancia;
        this.equipos = new ArrayList<>();
    }

    public void inscribirEquipo(Equipo e) {
        equipos.add(e);
    }

    public void simularCarrera() {
        Random rand = new Random();
        System.out.println("--- SIMULANDO CARRERA ---");
        for (Equipo equipo : equipos) {
            for (Ciclista c : equipo.getCiclistas()) {
                double rendimiento = c.calcularRendimiento();
                double velocidadBase = 30;
                double tiempoBase = distancia / (velocidadBase + rendimiento);
                int tiempoFinal = (int) tiempoBase + rand.nextInt(11);
                c.setTiempoAcumulado(tiempoFinal);
            }
        }
    }

    public void mostrarClasificacion() {
        ArrayList<Ciclista> todos = new ArrayList<>();
        for (Equipo e : equipos) {
            todos.addAll((Collection<? extends Ciclista>) e.getCiclistas());
        }

        Collections.sort(todos, Comparator.comparingInt(Ciclista::getTiempoAcumulado));

        System.out.println("--- CLASIFICACIÓN FINAL ---");
        int pos = 1;
        for (Ciclista c : todos) {
            System.out.println(pos + "°: " + c.getNombre() + " - " + c.getTiempoAcumulado() + " min");
            pos++;
        }

        System.out.println("--- TIEMPO TOTAL POR EQUIPO ---");
        for (Equipo e : equipos) {
            System.out.println(e.getNombre() + ": " + e.calcularTiempoTotalEquipo() + " min");
        }
    }
}
