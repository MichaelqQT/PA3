package com.mfqt.mapeoequipos.domain;

public class Registro {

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

    public Registro(String item, String numeroEquipo, String componente, String sustento,
                    Integer cantidad, String marca, String modelo, String serie,
                    String anioFabricacion, String procedencia, String lote, String ambiente,
                    String precio, String obsEquipo, String obsFftt) {

        this.item = item;
        this.numeroEquipo = numeroEquipo;
        this.componente = componente;
        this.sustento = sustento;
        this.cantidad = cantidad;
        this.marca = marca;
        this.modelo = modelo;
        this.serie = serie;
        this.anioFabricacion = anioFabricacion;
        this.procedencia = procedencia;
        this.lote = lote;
        this.ambiente = ambiente;
        this.precio = precio;
        this.obsEquipo = obsEquipo;
        this.obsFftt = obsFftt;
    }
}
