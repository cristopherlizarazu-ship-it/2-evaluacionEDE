package alumnadoCentro;

public class Alumno {
	private int nif;
	private String nombre;
	private Ciclo ciclo;
	private boolean repetidor;
	public Alumno(int nif, String nombre, Ciclo ciclo, boolean repetidor) {
		super();
		this.nif = nif;
		this.nombre = nombre;
		this.ciclo = ciclo;
		this.repetidor = repetidor;
	}
	@Override
	public String toString() {
		return "Alumno [nif=" + nif + ", nombre=" + nombre + ", ciclo=" + ciclo + ", repetidor=" + repetidor + "]";
	}
	public int getNif() {
		return nif;
	}
	public void setNif(int nif) {
		this.nif = nif;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public Ciclo getCiclo() {
		return ciclo;
	}
	public void setCiclo(Ciclo ciclo) {
		this.ciclo = ciclo;
	}
	public boolean isRepetidor() {
		return repetidor;
	}
	public void setRepetidor(boolean repetidor) {
		this.repetidor = repetidor;
	}

}
