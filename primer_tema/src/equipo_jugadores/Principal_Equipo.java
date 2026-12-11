package equipo_jugadores;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Principal_Equipo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub	
		  Scanner sc = new Scanner(System.in);
        ArrayList<Equipo> equipos = new ArrayList<>();
        
        Equipo equipo1 = new Equipo("Betiz", "APEX", LocalDate.parse("2000-01-10"));
        equipo1.agregarJugador(new Jugador("habrahan mateo", 19, 120));
        equipo1.agregarJugador(new Jugador("Mateo", 21, 95));
        equipo1.agregarJugador(new Jugador("Sofía", 19, 140));

        Equipo equipo2 = new Equipo("Barça", "TETRIZ", LocalDate.parse("1900-09-16"));
        equipo2.agregarJugador(new Jugador("puyol", 22, 110));
        equipo2.agregarJugador(new Jugador("messi", 20, 150));
        equipo2.agregarJugador(new Jugador("pedri", 23, 80));

        Equipo equipo3 = new Equipo("Real madrid", "BRAWL STARS", LocalDate.parse("2001-12-01"));
        equipo3.agregarJugador(new Jugador("el bicho", 18, 130));
        equipo3.agregarJugador(new Jugador("ramos", 20, 105));
        equipo3.agregarJugador(new Jugador("cristo", 21, 90));

        equipos.add(equipo1);
        equipos.add(equipo2);
        equipos.add(equipo3);

        System.out.println("--- EQUIPOS Y JUGADORES ---");
        for (int i = 0; i < equipos.size(); i++) {
            Equipo eq = equipos.get(i);
            System.out.println("\nEquipo: " + eq.getNombre() + " | Videojuego: " + eq.getVideojuego()+ "| Año creacion: "+eq.getCreacion());
            ArrayList<Jugador> listaJugadores = eq.getJugadores();
            for (int j = 0; j < listaJugadores.size(); j++) {
                Jugador jug = listaJugadores.get(j);
                System.out.println("  - " + jug.getNombre()
                        + " | Edad: " + jug.getEdad()
                        + " | Puntuación: " + jug.getPuntuacion());
            }
        }
        Collections.sort(equipos);
        for(int i=0;i<equipos.size();i++) {
            Equipo eq = equipos.get(i);
            System.out.println("\nEquipo: " + eq.getNombre() + " | Videojuego: " + eq.getVideojuego()+ "| Año creacion: "+eq.getCreacion());
            ArrayList<Jugador> listaJugadores = eq.getJugadores();
            for (int j = 0; j < listaJugadores.size(); j++) {
                Jugador jug = listaJugadores.get(j);
                System.out.println("  - " + jug.getNombre()
                        + " | Edad: " + jug.getEdad()
                        + " | Puntuación: " + jug.getPuntuacion());
            }
        	
        }
        System.out.println("introduce una fecha: ");
        LocalDate fechaInt=LocalDate.parse(sc.nextLine());
        for(int i=0;i<equipos.size();i++) {
        	Equipo eq =equipos.get(i);
        	if(fechaInt<=eq.getCreacion()) {
        		
        	}
        }
        
        System.out.println("\n--- SUMAR PUNTOS ---");
        System.out.print("Introduce el nombre del equipo: ");
        String nombreEquipoBuscado = sc.nextLine();
        System.out.print("Introduce el nombre del jugador: ");
        String nombreJugadorBuscado = sc.nextLine();
        Equipo equipoEncontrado = null;
        for (Equipo eq : equipos) {
            if (eq.getNombre().equalsIgnoreCase(nombreEquipoBuscado)) {
                equipoEncontrado = eq;
                break;
            }
        }
        if (equipoEncontrado == null) {
            System.out.println("Error: No se encontró el equipo '" + nombreEquipoBuscado + "'.");
        } else {
            Jugador jugadorEncontrado = null;
            for (Jugador jug : equipoEncontrado.getJugadores()) {
                if (jug.getNombre().equalsIgnoreCase(nombreJugadorBuscado)) {
                    jugadorEncontrado = jug;
                    break;
                }
            }
            if (jugadorEncontrado == null) {
                System.out.println("Error: El jugador '" + nombreJugadorBuscado + "' no pertenece al equipo '" + equipoEncontrado.getNombre() + "'.");
            } else {
                System.out.print("Introduce la cantidad de puntos a sumar: ");
                int puntosASumar = Integer.parseInt(sc.nextLine());
                jugadorEncontrado.sumarPuntos(puntosASumar);
                System.out.println("Puntuación actualizada. Nueva puntuación de "
                        + jugadorEncontrado.getNombre() + ": " + jugadorEncontrado.getPuntuacion());
            }
        }
   
        
        System.out.println("\n--- BUSCAR JUGADORES POR EDAD ---");
        System.out.print("Introduce la edad a buscar: ");
        int edadBuscada = Integer.parseInt(sc.nextLine());

        boolean encontradoAlguno = false;
        System.out.println("Jugadores con " + edadBuscada + " años:");
        for (Equipo eq : equipos) {
            for (Jugador jug : eq.getJugadores()) {
                if (jug.getEdad() == edadBuscada) {
                    System.out.println("- " + jug.getNombre() + " (Equipo: " + eq.getNombre() + ")");
                    encontradoAlguno = true;
                }
            }
        }
        if (!encontradoAlguno) {
            System.out.println("No hay ningún jugador con " + edadBuscada + " años.");
        }
        sc.close();
    }
	}