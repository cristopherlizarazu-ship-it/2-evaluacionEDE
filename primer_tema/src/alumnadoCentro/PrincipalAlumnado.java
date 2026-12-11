package alumnadoCentro;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ListIterator;
import java.util.Scanner;

public class PrincipalAlumnado {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*Scanner teclado = new Scanner(System.in);
		ArrayList<Alumno> alumno = new ArrayList<Alumno>();
		alumno.add(new Alumno("654654", "marcos", LocalDate.parse("2005, 8, 8"), Ciclo.DAM, false));
		alumno.add(new Alumno("654654", "marcos", LocalDate.parse("2005, 8, 8"), Ciclo.DAW, false));

		char opcion;
		do {
			System.out.println("A. Matricula alumno/a/s");
			System.out.println("B. Listado de alumno/a/s");
			System.out.println("C. Listado de toda la informacion disponible de un alumno/a");
			System.out.println("D. Modificar los datos de un alumno");
			System.out.println("E. Modificar el campo repetidor de los alumnos de DAW con una edad determinada");
			System.out.println("F. Dar de baja a un alumno/a");
			System.out.println("G. salir");
			opcion = teclado.nextLine().charAt(0);
			switch (opcion) {
			case 'A':
				matricularAlumno(alumno, teclado);
				break;
			case 'B':
				break;
			case 'C':
				break;
			case 'D':modificar(alumno, teclado);
				break;
			case 'E':
				break;
			case 'F':darDeBaja(alumno, teclado);
				break;
			case 'G':System.out.println("saliendo del programa");
				break;
			default:
				System.out.println("opcion no valida");
			}
		} while (opcion != 'G');
		teclado.close();
	}

	public static void matricularAlumno(ArrayList<Alumno> alumno, Scanner teclado) {

		String continuar;

		do {

			System.out.print("Introduce el NIF del alumno: ");

			String nif = teclado.nextLine().trim();

			boolean tieneDam = false;

			boolean tieneDaw = false;

			String nombreExistente = null;

			LocalDate fechaExistente = null;

			for (Alumno a : alumno) {

				if (a.getNif().equalsIgnoreCase(nif)) {

					nombreExistente = a.getNombre();

					fechaExistente = a.getFechaNacimiento();

					if (a.getCiclo() == Ciclo.DAM) {

						tieneDam = true;

					} else if (a.getCiclo() == Ciclo.DAW) {

						tieneDaw = true;

					}

				}

			}

			if (tieneDam && tieneDaw) {

				System.out.println("Alumno/a ya introducido");

			} else {

				Ciclo cicloElegido;

				if (tieneDam) {

					System.out.println("El alumno ya está matriculado en DAM. Solo puede matricularse en DAW.");

					cicloElegido = Ciclo.DAW;

				} else if (tieneDaw) {

					System.out.println("El alumno ya está matriculado en DAW. Solo puede matricularse en DAM.");

					cicloElegido = Ciclo.DAM;

				} else {

					System.out.print("Introduce el ciclo (DAM o DAW): ");

					cicloElegido = Ciclo.valueOf(teclado.nextLine().trim().toUpperCase());

				}

				String nombre;

				LocalDate fechaNacimiento;

				if (nombreExistente != null && fechaExistente != null) {

					nombre = nombreExistente;

					fechaNacimiento = fechaExistente;

				} else {

					System.out.print("Introduce el nombre: ");

					nombre = teclado.nextLine().trim();

					System.out.print("Fecha nacimiento (AAAA-MM-DD): ");

					fechaNacimiento = LocalDate.parse(teclado.nextLine().trim());

				}

				System.out.print("¿Es repetidor/a? (true/false): ");

				boolean repetidor = Boolean.parseBoolean(teclado.nextLine().trim());

				alumno.add(new Alumno(nif, nombre, fechaNacimiento, cicloElegido, repetidor));

				System.out.println("Alumno matriculado correctamente en " + cicloElegido + ".");

			}

			System.out.print("¿Deseas matricular otro/a alumno/a? (S/N): ");

			continuar = teclado.nextLine().trim();

		} while (continuar.equalsIgnoreCase("S"));

	}

	public static void modificar(ArrayList<Alumno> alumno, Scanner teclado) {
		// para comprobar si el array list esta vacio o no
		if (alumno.isEmpty()) {
			System.out.println("AVISO: no hay alumnos introducidos");
			return;
		}
		String nifInt;
		System.out.println("introduce el NIF  del alumno: ");
		String nif = teclado.nextLine();
		
		ListIterator<Alumno> ItAlumnos = alumno.listIterator();
		for (int i = 0; i < alumno.size(); i++) {
			
			if (nif.equalsIgnoreCase(alumno.get(i).getNif())) {
				
				System.out.println("¿Estas seguro que quieres modificar el NIF?");
				
				boolean respuesta = teclado.nextBoolean();
				
				teclado.nextLine();
				
				if (respuesta) {
					
					System.out.println("introduce el nuevo nif: ");
					nifInt = teclado.nextLine();
					
					while (ItAlumnos.hasNext()) {
						
						Alumno alumnos = ItAlumnos.next();
						
						if (alumnos.getNif().equalsIgnoreCase(nifInt)) {
							System.out.println("el NIF introducido ya pertenece a un alumno");
							
						} else {
							alumno.get(i).setNif(nifInt);
							System.out.println("NIF modificado correctamente");
							break;
						}
					}
					
				}
					
				
			}
		}
	}
	public static void modificarConEdad (ArrayList<Alumno> alumno, Scanner teclado) {
		if (alumno.isEmpty()) {
			System.out.println("AVISO: no hay alumnos introducidos");
			return;
		}
		
	System.out.println("introduce la edad: ");
	int edad= Integer.parseInt(teclado.nextLine());
	boolean encontrados =false;
	Alumno alumnos=itAlumno.next();
	
		
	}

	public static void darDeBaja(ArrayList<Alumno> alumno, Scanner teclado) {
		// para comprobar si el array list esta vacio o no
		if (alumno.isEmpty()) {
			System.out.println("AVISO: no hay alumnos introducidos");
			return;
		}
		System.out.println("Introduce el NIF del alumno: ");
		String nif = teclado.nextLine();
		boolean encontrado = false;
		ListIterator<Alumno> itAlumno = alumno.listIterator();
		while (itAlumno.hasNext()) {
			Alumno alumnos = itAlumno.next();
			if (alumnos.getNif().equalsIgnoreCase(nif)) {
				encontrado = true;
				itAlumno.remove();
			}
			if (encontrado == false) {
				System.out.println("ERROR: no existe ningun alumno con ese NIF");
				return;
			}
		}
		for (Alumno alumnos : alumno) {
			System.out.println(alumnos.toString());
		}
		//para ordenar String 
		ArrayList<String> nombresAl=new ArrayList<String>();
		nombresAl.add("pepe");
		nombresAl.add("Alba");
		nombresAl.add("Aratz");
		System.out.println(nombresAl.get(0).compareToIgnoreCase(nombresAl.get(1)));

		for(String nombre:nombresAl) 
			System.out.println(nombre);
		
			Collections.sort(nombresAl);
			for(String nombre:nombresAl)
		System.out.println(nombre);
			//compara cual esta mas serca de la A cuando es -15 o mas serca de la z 15
			System.out.println(nombresAl.get(0).compareToIgnoreCase(nombresAl.get(1)));
			System.out.println("alba".compareToIgnoreCase("pepe"));*/
		
		ArrayList<Alumno> alumnos = new ArrayList<Alumno>();
		alumnos.add(new Alumno("654654", "ariana", LocalDate.parse("2008-08-08"), Ciclo.DAW, false));
		alumnos.add(new Alumno("659654", "marcos", LocalDate.parse("2008-08-07"), Ciclo.DAM, true));
		for(Alumno alumno: alumnos) {
			System.out.println(alumno.toString());
		}
		Collections.sort(alumnos);
		for( Alumno alumno: alumnos) {
			System.out.println(alumno.toString());
		}
	}
		
}
