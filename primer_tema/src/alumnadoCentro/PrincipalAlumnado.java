package alumnadoCentro;

import java.util.Scanner;

public class PrincipalAlumnado {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado=new Scanner(System.in);
		Alumno[] alumnos =new Alumno[3];
		
		int opcion;
		do {
			System.out.println("1. Matricula alumno/a/s");
			System.out.println("2. Listado de alumno/a/s");
			System.out.println("3. Listado de toda la informacion disponible de un alumno/a");
			System.out.println("4. Modificar los datos de un alumno");
			System.out.println("5. Modificar el campo repetidor de los alumnos de DAW con una edad determinada");
			System.out.println("6. Dar de baja a un alumno/a");
			System.out.println("7. salir");
			opcion=teclado.nextLine().charAt(0);
			switch(opcion)
			{
			case 1:matricula(alumnos,teclado);
				break;
			case 2:
				break;
			case 3:
				break;
			case 4:
				break;
			case 5:
				break;
			case 6:
				break;
			case 7:
				break;
				default:
					System.out.println("opcion no valida");
			}
		}while (opcion==7);
		teclado.close();
	}
	public static void matricula(Alumno[] alumnos, Scanner teclado) {
		int nif;
		System.out.println("introduce el nif: ");
		nif=teclado.nextInt();
		for(int i=0;i<alumnos.length;i++) {
			if(nif==alumnos[i].getNif()) {
				System.out.println("el alumno: "+alumnos[i].getNombre()+" esta matriculado en: "+ alumnos[i].getCiclo());
			}
		}
		
	}

}
