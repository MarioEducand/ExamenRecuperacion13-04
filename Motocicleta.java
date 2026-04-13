package ra4y7.Cano;

public class Motocicleta extends Terrestre {
	
	public Motocicleta(String nombre, int capacidad, String matricula, int anioFabricacion, Color color) {
		super(nombre, capacidad, matricula, anioFabricacion, color);
	}

	// compara la matricula 1 con la matricula o
	@Override
	public int compareTo(Terrestre o) {
		return matricula.compareTo(o.matricula);
	}

	@Override
	public void equals() {
		
	}

	@Override
	public String toString() {
		return "Motocicleta [matricula=" + matricula + ", anioFabricacion=" + anioFabricacion + ", nombre=" + nombre
				+ ", capacidad=" + capacidad + ", color= " + color + "]";
	}
	
	
}
