package ganaderiaModel;

import java.util.Date;

// CREACION DE LA CLASE ANIMAL Y SUS ATRIBUTOS
public class Animal {
	private int idAnimal;
	private String crotal;
	private String nombre;
	private String raza;
	private String sexo;
	private Date fechaNacimiento;
	private String observaciones;
	private int idParcela;
	
	// CONSTRUCTOR VACIO
	public Animal() {}
	
	//CONSTRUCTOR LLENO
	public Animal(int idAnimal, String crotal, String nombre, String raza, String sexo, Date fechaNacimiento, String observaciones, int idParcela) {
		this.idAnimal = idAnimal;
        this.crotal = crotal;
        this.nombre = nombre;
        this.raza = raza;
        this.sexo = sexo;
        this.fechaNacimiento = fechaNacimiento;
        this.observaciones = observaciones;
        this.idParcela = idParcela;
	}

	public int getIdAnimal() {
		return idAnimal;
	}

	public void setIdAnimal(int idAnimal) {
		this.idAnimal = idAnimal;
	}

	public String getCrotal() {
		return crotal;
	}

	public void setCrotal(String crotal) {
		this.crotal = crotal;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getRaza() {
		return raza;
	}

	public void setRaza(String raza) {
		this.raza = raza;
	}

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public Date getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(Date fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public int getIdParcela() {
		return idParcela;
	}

	public void setIdParcela(int idParcela) {
		this.idParcela = idParcela;
	}

	@Override
	public String toString() {
		return "Animal [idAnimal=" + idAnimal + ", crotal=" + crotal + ", nombre=" + nombre + ", raza=" + raza
				+ ", sexo=" + sexo + ", fechaNacimiento=" + fechaNacimiento + ", observaciones=" + observaciones
				+ ", idParcela=" + idParcela + "]";
	}
	
}
