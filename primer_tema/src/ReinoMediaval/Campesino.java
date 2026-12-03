package ReinoMediaval;

public class Campesino extends Personaje{
	private String herramienta;
	private int cosechaRecolectada;
	
	public Campesino(String nombre, int nivel, int puntosVida, String herramienta, int cosechaRecolectada) {
		super(nombre, nivel, puntosVida);
		this.herramienta = herramienta;
		this.cosechaRecolectada = cosechaRecolectada;
	}
	@Override
	public void play() {
		int cosecha=0;
		cosechaRecolectada=cosecha+cosechaRecolectada;
		if (herramienta.equalsIgnoreCase("azada")) {
			cosecha=5;
		}
		else if(herramienta.equalsIgnoreCase("hoz")) {
			cosecha=3;
		}
		else {
			cosecha=2;
		}
	}
		public void venderCosecha() {
			int monedas=100*cosechaRecolectada;
			System.out.println("monedas ganadas"+monedas);
			cosechaRecolectada=0;
			
		}
			
	
	

}
