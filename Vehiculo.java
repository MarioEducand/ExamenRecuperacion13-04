package ra4y7.Cano;

public abstract class Vehiculo {
	// Creo atributos protected ya que lo puede ver cualquier clase heredada
	protected String nombre;
	protected int capacidad;
	protected int transportadas;
	Color color;
	
	public Vehiculo(String nombre, int capacidad) {
		super();
		this.nombre = nombre;
		this.capacidad = capacidad;
	}
	
	public String mostrarTipo() {
		return this.nombre;
	}
	
	// Método get que nos permite devolver el nombre del vehículo que necesitemos.
	public String getNombre() {
		return nombre;
	}

	// Método que devuelve cuantas personas han sido transportadas 
	public int transportar(int personas) {
		if(personas <= capacidad) {
			transportadas = transportadas + personas;
			return transportadas;
		} else {
			System.out.println("No se pueden transportar tantas personas. Capacidad excedida.");
		}
		return personas;
	}

	@Override
	public String toString() {
		return "Vehiculo [nombre=" + nombre + ", capacidad=" + capacidad + ", transportadas=" + transportadas
				+ ", color=" + color + "]";
	}
	
	
}
