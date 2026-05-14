package com.ganaderia.app.model;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "parcela")
public class Parcela {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id_parcela")
    private int idParcela;

    @ColumnInfo(name = "nombre")
    private String nombre;

    @ColumnInfo(name = "ubicacion")
    private String ubicacion;

    @ColumnInfo(name = "descripcion")
    private String descripcion;

    // Constructores, getters y setters

    public Parcela(String nombre, String ubicacion, String descripcion) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.descripcion = descripcion;
    }

    // Getters
    public int getIdParcela() { return idParcela; }
    public String getNombre() { return nombre; }
    public String getUbicacion() { return ubicacion; }
    public String getDescripcion() { return descripcion; }

    // Setters
    public void setIdParcela(int idParcela) { this.idParcela = idParcela; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
