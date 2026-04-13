package ra4y7.Cano;

public class Coche extends Terrestre {

	public Coche(String nombre, int capacidad, String matricula, int anioFabricacion, Color color) {
		super(nombre, capacidad, matricula, anioFabricacion, color);
	}

	@Override
	public int compareTo(Terrestre o) {
		return matricula.compareTo(o.matricula);
	}

	@Override
	public void equals() {
		
	}

	@Override
	public String toString() {
		return "Coche [matricula=" + matricula + ", anioFabricacion=" + anioFabricacion + ", color=" + color
				+ ", nombre=" + nombre + ", capacidad=" + capacidad + "]";
	}
	
	
}
