package ra4y7.Cano;
// implementa la interzaf comparable para poder comparar y ordenar
public abstract class Terrestre extends Vehiculo implements Comparable<Terrestre> {
	protected String matricula;
	protected int anioFabricacion;
	Color color;
	
	public Terrestre(String nombre, int capacidad, String matricula, int anioFabricacion, Color color) {
		super(nombre, capacidad);
		this.anioFabricacion = anioFabricacion;
		this.matricula = matricula;
		this.color = color;
	}

	public abstract void equals();
	
	// compara t1 con t2 para ver cuantos años tiene de diferencia
	public static int compararPorAnio(Terrestre t1, Terrestre t2) {
		return t1.anioFabricacion - t2.anioFabricacion;
	}

	@Override
	public String toString() {
		return "Terrestre [matricula=" + matricula + ", anioFabricacion=" + anioFabricacion + ", color=" + color + "]";
	}
	
	
}
