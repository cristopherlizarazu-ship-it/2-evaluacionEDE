package equipo_jugadores;

import java.time.LocalDate;
import java.util.ArrayList;

public class Equipo implements Comparable<Equipo>{
private String nombre;
private String videojuego;
private LocalDate creacion;
private ArrayList<Jugador> jugadores;

public Equipo(String nombre, String videojuego,LocalDate creacion) {
    this.nombre = nombre;
    this.videojuego = videojuego;
    this.creacion = creacion;
    this.jugadores = new ArrayList<>();

}
public Equipo(String nombre, String videojuego, LocalDate creacion, ArrayList<Jugador> jugadores) {
    this.nombre = nombre;
    this.videojuego = videojuego;
    this.creacion = creacion;
    this.jugadores = (jugadores != null) ? jugadores : new ArrayList<>();
}
public LocalDate getCreacion() {
	return creacion;
}
public void setCreacion(LocalDate creacion) {
	this.creacion = creacion;
}
public void agregarJugador(Jugador jugador) {
    if (jugador != null) {
        this.jugadores.add(jugador);
    }
}
public String getNombre() {
    return nombre;
}
public void setNombre(String nombre) {
    this.nombre = nombre;
}
public String getVideojuego() {
    return videojuego;
}
public void setVideojuego(String videojuego) {
    this.videojuego = videojuego;

}
public ArrayList<Jugador> getJugadores() {
    return jugadores;

}
public void setJugadores(ArrayList<Jugador> jugadores) {
    this.jugadores = jugadores;

}
@Override
public String toString() {
	return "Equipo [nombre=" + nombre + ", videojuego=" + videojuego + ", jugadores=" + jugadores + ", creacion="
			+ creacion + "]";
}
@Override
public int compareTo(Equipo o) {
	// TODO Auto-generated method stub
	return this.creacion.compareTo(o.creacion);
}

}
