package ganaderiaModel;

public class Parcela {
	
	//ATRIBUTOS
	private int idParcela;
	private String nombre;
	private String ubicacion;
	private String descripcion;
	
	//CONSTRUCTOR VACIO
	public Parcela() {}
	
	//CONSTRUCTOR COMPLETO
	public Parcela (int idParcela, String nombre, String ubicacion, String descripcion) {
		this.idParcela = idParcela;
		this.nombre = nombre;
		this.ubicacion = ubicacion;
		this.descripcion = descripcion;
	}
	
	//GETTERS N SETTERS
	public int getIdParcela() { return idParcela; }
	public void setIdParcela(int idParcela) { this.idParcela = idParcela; }
	
	public String getNombre() { return nombre; }
	public void setNombre(String nombre) { this.nombre = nombre; }

	public String getUbicacion() { return ubicacion; }
	public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
	
	public String getDescripcion() { return descripcion; }
	public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
	
	@Override
	public String toString() {
		return "ID: " + idParcela + " | Nombre: " + nombre + "| Ubicacion: " + ubicacion + "| Descripcion: " + descripcion;
	}
}
