package ra4y7.Cano;

public class Garaje {
	private Vehiculo vehiculoActual;

	
	public Garaje() {
		super();
		// Marcamos que es null ya que viene de una clase y tenemos que indicar que el garaje está vacío 
		this.vehiculoActual = null;
	}

	
	public void entrar(Vehiculo v) {
		if (vehiculoActual == null) {
			vehiculoActual = v;
		} else {
			System.out.println("Garaje ocupado.");
		}
	}
	
	public void salir() {
		System.out.println("El vehículo " + vehiculoActual.getNombre() + " acaba de salir.");
		vehiculoActual = null;
	}
	
	public void mostrarEstado() {
		System.out.println(vehiculoActual.getNombre());
	}

}
