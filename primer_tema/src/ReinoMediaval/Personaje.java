package ReinoMediaval;

public class Personaje {
	private String nombre;
	private int nivel;
	private int puntosVida;
	private static int numeroPersonajes=0;
	
	public Personaje(String nombre, int nivel, int puntosVida) {
		super();
		this.nombre = nombre;
		this.nivel = nivel;
		this.puntosVida = puntosVida;
		numeroPersonajes++;
	}
	
	public static int getNumeroPersonajes() {
		return numeroPersonajes;
	}

	public static void setNumeroPersonajes(int numeroPersonajes) {
		Personaje.numeroPersonajes = numeroPersonajes;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getNivel() {
		return nivel;
	}

	public void setNivel(int nivel) {
		this.nivel = nivel;
	}

	public int getPuntosVida() {
		return puntosVida;
	}

	public void setPuntosVida(int puntosVida) {
		this.puntosVida = puntosVida;
	}

	
	public void presentarse() {
		System.out.println("nombre: "+nombre+"\nnivel: "+nivel+"\npuntos de vida: "+puntosVida); 
	}
public void play() {
	
		
	}
public void recibirDanio(int cantidad) {
	puntosVida=puntosVida-cantidad;
}

}
