package com.mfqt.mapeoequipos.data.db.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "registros")
public class RegistroEntity {

    @PrimaryKey(autoGenerate = true)
    public long id;

    public String item;
    public String numeroEquipo;
    public String componente;
    public String sustento;
    public Integer cantidad;
    public String marca;
    public String modelo;
    public String serie;
    public String anioFabricacion;
    public String procedencia;
    public String lote;
    public String ambiente;
    public String precio;
    public String obsEquipo;
    public String obsFftt;
}
