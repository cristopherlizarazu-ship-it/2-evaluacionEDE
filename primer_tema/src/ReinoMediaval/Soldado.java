package ReinoMediaval;

public class Soldado extends Personaje{
	private String arma;
	private int armadura;
	
	public Soldado(String nombre, int nivel, int puntosVida, String arma, int armadura) {
		super(nombre, nivel, puntosVida);
		this.arma = arma;
		this.armadura = armadura;
	}
	@Override
	public void play() {
		int danio;
		if(arma.equalsIgnoreCase("lanza")) {
			danio=5;
		}
		else if(arma.equalsIgnoreCase("espada larga")) {
			danio=6;
		}
		else {
			danio=4;
		}
		
}
	@Override
	public void recibirDanio(int cantidad) {
		int danioFinal=cantidad-armadura;
		if (danioFinal<0) {
			danioFinal=0;
		}
		setPuntosVida(getPuntosVida()-danioFinal);
	}
}