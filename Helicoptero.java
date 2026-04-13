package ra4y7.Cano;

public class Helicoptero extends Aereo {

	
	public Helicoptero(String nombre, int capacidad, int altitud, String codigo) {
		super(nombre, capacidad, altitud, codigo);
	}
	
	// metodo string que devuelve el vehículo y la altura a la que vuela
	@Override
	public String volar() {
		return nombre + " volando a " + altitud + " pies.";
	}


	@Override
	public String toString() {
		return "Helicoptero [altitud=" + altitud + ", nombre=" + nombre + ", capacidad=" + capacidad + ", codigo= " + codigo + "]";
	}
	
}
