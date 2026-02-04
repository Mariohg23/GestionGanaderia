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
	private String tipoAnimal;
	private String estado;
	private String origen;
	private Date fechaAlta;
	
	// CONSTRUCTOR VACIO
	public Animal() {}
	
	//CONSTRUCTOR LLENO
	public Animal(int idAnimal, String crotal, String nombre, String raza, String sexo, Date fechaNacimiento, String observaciones, int idParcela, String tipoAnimal, String estado, String origen, Date fechaAlta) {
		this.idAnimal = idAnimal;
        this.crotal = crotal;
        this.nombre = nombre;
        this.raza = raza;
        this.sexo = sexo;
        this.fechaNacimiento = fechaNacimiento;
        this.observaciones = observaciones;
        this.idParcela = idParcela;
        this.tipoAnimal = tipoAnimal;
        this.estado = estado;
        this.origen = origen;
        this.fechaAlta = fechaAlta;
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
	
	public String getTipoAnimal() {
		return tipoAnimal;
	}
	
	public void setTipoAnimal(String tipoAnimal) {
		this.tipoAnimal = tipoAnimal;
	}
	
	public String getEstado() {
		return estado;
	}
	
	public void setEstado(String estado) {
		this.estado = estado;
	}
	
	public String getOrigen() {
		return origen;
	}
	
	public void setOrigen(String origen) {
		this.origen = origen;
	}
	
	public Date getFechaAlta() {
		return fechaAlta;
	}
	
	public void setFechaAlta(Date fechaAlta) {
		this.fechaAlta = fechaAlta;
	}

	@Override
	public String toString() {
		return "Animal [idAnimal=" + idAnimal + ", crotal=" + crotal + ", nombre=" + nombre + ", raza=" + raza
				+ ", sexo=" + sexo + ", fechaNacimiento=" + fechaNacimiento + ", observaciones=" + observaciones
				+ ", idParcela=" + idParcela + ", tipo animal="+ tipoAnimal + ", estado=" + estado + ", origen= " + origen + ", fecha alta= "+ fechaAlta + "]";
	}
	
}
