package principalReinoMediaval;

import java.util.ArrayList;
import java.util.Scanner;

import ReinoMediaval.*;
public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado=new Scanner(System.in);
		//Personaje soldado=new Soldado("universal",5, 55, "lanza",50);
	//	soldado.play();
	//	soldado.metodoSoloPersonaje();
		Personaje[] personajes=new Personaje[3];
		insertar(personajes);
		recorrerArrayMostrandoCampesino(personajes);
		System.out.println("numero de personajes creados: "+Personaje.getNumeroPersonajes());
		ArrayList<Personaje> personajesAL=new ArrayList<Personaje>();
		for (int i=0;i<4;i++) {
			//añadir
			personajesAL.add(new Campesino("campesino"+i, 5, 55, "hoz", 20));
		}
		//mostrar
		for(int i=0;i<personajesAL.size();i++) {
			personajesAL.get(i).presentarse();
		}
		//eliminar campesino
		personajesAL.remove(1);//elimina los huecos
		for(int i=0;i<personajesAL.size();i++) {
			if(personajesAL.get(i)!=null) {
				
			}
				
		}

	}
	public static void insertar(Personaje[]personajes) {
		
		personajes[0]= new Mago("pepe", 15, 30, 5, Ataque.FUEGO);
		personajes[1]= new Soldado("paco", 30, 15, "espada larga", 5);
		personajes[2]= new Campesino("pedro", 15, 30, "azada",10);
		
	}
	public static void recorrerArrayMostrandoCampesino(Personaje[] personajes) {
		for(int i=0;i<personajes.length;i++) {
			if(personajes[i]!=null && personajes[i] instanceof Campesino) {
				personajes[i].presentarse();
			}
		}
	}
}
