package mascotas;

import java.util.ArrayList;
import java.util.Collections;

public class PrincipalMascotas {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> nombresAl=new ArrayList<String>();
		nombresAl.add("pepe");
		nombresAl.add("Alba");
		nombresAl.add("Aratz");
		for(String nombre:nombresAl) 
			System.out.println(nombre);
			Collections.sort(nombresAl);
			for(String nombre:nombresAl)
		System.out.println(nombre);
	}

}
