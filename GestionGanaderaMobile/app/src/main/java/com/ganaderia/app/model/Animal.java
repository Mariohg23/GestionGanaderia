package com.ganaderia.app.model;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;
import java.util.Date;

@Entity(tableName = "animal",
        foreignKeys = @ForeignKey(entity = Parcela.class,
                                  parentColumns = "id_parcela",
                                  childColumns = "id_parcela",
                                  onDelete = ForeignKey.SET_NULL))
public class Animal {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id_animal")
    private int idAnimal;

    @ColumnInfo(name = "crotal")
    private String crotal;

    @ColumnInfo(name = "nombre")
    private String nombre;

    @ColumnInfo(name = "raza")
    private String raza;

    @ColumnInfo(name = "sexo")
    private String sexo;

    @ColumnInfo(name = "fecha_nacimiento")
    private Date fechaNacimiento;
    
    @ColumnInfo(name = "observaciones")
    private String observaciones;

    @ColumnInfo(name = "id_parcela", index = true)
    private Integer idParcela;

    @ColumnInfo(name = "tipo_animal")
    private String tipoAnimal;

    @ColumnInfo(name = "estado")
    private String estado;

    @ColumnInfo(name = "origen")
    private String origen;

    @ColumnInfo(name = "fecha_alta")
    private Date fechaAlta;

    // Constructores, getters y setters

    public Animal(String crotal, String nombre, String raza, String sexo, Date fechaNacimiento, String observaciones, Integer idParcela, String tipoAnimal, String estado, String origen, Date fechaAlta) {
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

    // Getters
    public int getIdAnimal() { return idAnimal; }
    public String getCrotal() { return crotal; }
    public String getNombre() { return nombre; }
    public String getRaza() { return raza; }
    public String getSexo() { return sexo; }
    public Date getFechaNacimiento() { return fechaNacimiento; }
    public String getObservaciones() { return observaciones; }
    public Integer getIdParcela() { return idParcela; }
    public String getTipoAnimal() { return tipoAnimal; }
    public String getEstado() { return estado; }
    public String getOrigen() { return origen; }
    public Date getFechaAlta() { return fechaAlta; }

    // Setters
    public void setIdAnimal(int idAnimal) { this.idAnimal = idAnimal; }
    public void setCrotal(String crotal) { this.crotal = crotal; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setRaza(String raza) { this.raza = raza; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public void setFechaNacimiento(Date fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
    public void setIdParcela(Integer idParcela) { this.idParcela = idParcela; }
    public void setTipoAnimal(String tipoAnimal) { this.tipoAnimal = tipoAnimal; }
    public void setEstado(String estado) { this.estado = estado; }
    public void setOrigen(String origen) { this.origen = origen; }
    public void setFechaAlta(Date fechaAlta) { this.fechaAlta = fechaAlta; }
}
