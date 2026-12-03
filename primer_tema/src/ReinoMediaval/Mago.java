package ReinoMediaval;

public class Mago extends Personaje{
 	private int hechizos;
	private Ataque ataque;
	public Mago(String nombre, int nivel, int puntosVida, int hechizos, Ataque ataque) {
		super(nombre, nivel, puntosVida);
		this.hechizos = hechizos;
		this.ataque = ataque;
	}
<<<<<<< HEAD
	public void meditar(int cantidad) {
	hechizos+=cantidad;
	}
	@Override
	public void presentarse() {
		super.presentarse();
		System.out.println("hechizos"+hechizos+"ataque"+ataque);
	}
	@Override
	public void play() {
		if(hechizos>0) {
			hechizos--;
			System.out.println("lanza un ataque magico"+ataque+"hechizos restantes"+hechizos);
		}
		else {
			System.out.println("no tienes hechizos, necesitas meditar");
		}
	}
	
=======
	public double meditar() {
		double cantidad=2;
		return hechizos+=cantidad;
	}
>>>>>>> 28a2cf47d2970271f9dfef6c3b2bbccdfed33457
}
