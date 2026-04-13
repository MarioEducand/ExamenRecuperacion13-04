package ra4y7.Cano;

public class Avioneta extends Aereo{
	
	public Avioneta(String nombre, int capacidad, int altitud, String codigo) {
		super(nombre, capacidad, altitud, codigo);
	}

	@Override
	public String volar() {
		return nombre + " volando a " + altitud + " pies.";
	}


	
	@Override
	public String toString() {
		return "Avioneta [altitud=" + altitud + ", nombre=" + nombre + ", capacidad=" + capacidad + ", codigo= " + codigo + "]";
	}
}
