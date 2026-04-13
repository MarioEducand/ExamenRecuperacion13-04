package ra4y7.Cano;

public abstract class Aereo extends Vehiculo{
	protected String codigo;
	protected int altitud;
	// Atributo estático ya que es de la misma instancia y cambia cada vez.
	protected static int totalAereos = 0;
	
	public Aereo(String nombre, int capacidad, int altitud, String codigo) {
		super(nombre, capacidad);
		this.codigo = codigo;
		this.altitud = altitud;
		// Atributo que hace que cada vez que se genere un vehículo aereo sume 1.
		totalAereos++;
	}
	
	public abstract String volar();

	public static int getTotalAereos() {
		return totalAereos;
	}
	
	// toString que describe la clase
	@Override
	public String toString() {
		return "Aereo [codigo=" + codigo + ", altitud=" + altitud + "]";
	}

	
	
}
