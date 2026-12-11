package alumnadoCentro;

import java.time.LocalDate;

public class Alumno implements Comparable<Alumno>{
	private String nif;
	private String nombre;
	private LocalDate fechaNacimiento;
	private Ciclo ciclo;
	private boolean repetidor;
	
	public Alumno(String nif, String nombre, LocalDate fechaNacimiento, Ciclo ciclo, boolean repetidor) {
		super();
		this.nif = nif;
		this.nombre = nombre;
		this.fechaNacimiento = fechaNacimiento;
		this.ciclo = ciclo;
		this.repetidor = repetidor;
	}
	
	
	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}


	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}


	@Override
	public String toString() {
		return "Alumno [nif=" + nif + ", nombre=" + nombre + ", fechaNacimiento=" + fechaNacimiento + ", ciclo=" + ciclo
				+ ", repetidor=" + repetidor + "]";
	}
	public String getNif() {
		return nif;
	}
	public void setNif(String nif) {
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


	@Override
	public int compareTo(Alumno o) {
		// TODO Auto-generated method stub
		
		// de "A" a la "Z"
		//return this.nombre.compareToIgnoreCase(o.nombre);
		
		// de menor a mayor
		//return this.fechaNacimiento.compareTo(o.fechaNacimiento);
		
		// segun el orden del ENUM
		return this.ciclo.compareTo(o.ciclo);
		
		//de "true" a "false"
		//return Boolean.compare(o.repetidor, this.repetidor);
		
		/*de "Z" a la "A"
		return o.nombre.compareToIgnoreCase(this.nombre);*/
	}

}
