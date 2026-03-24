/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package maincarrera;

/**
 *
 * @author Produccion
 */
public class MainCarrera {

  
    public static void main(String[] args) {
        Equipo teamVeloz = new Equipo("Team Veloz");
        teamVeloz.agregarCiclista(new Velocista("Juan Pérez", 7, 45));
        teamVeloz.agregarCiclista(new Escalador("Carlos Ruiz", 12, 8));
        teamVeloz.agregarCiclista(new Contrarrelojista("Luis Soto", 23, 0.9));

        Equipo montanerosElite = new Equipo("Montañeros Elite");
        montanerosElite.agregarCiclista(new Velocista("Ana García", 4, 48));
        montanerosElite.agregarCiclista(new Escalador("Marta López", 9, 9));
        montanerosElite.agregarCiclista(new Contrarrelojista("Pedro Díaz", 18, 0.7));

        Carrera carrera = new Carrera("Gran Premio de la Montaña", 150);
        carrera.inscribirEquipo(teamVeloz);
        carrera.inscribirEquipo(montanerosElite);

        carrera.simularCarrera();
        carrera.mostrarClasificacion();
    }
}
