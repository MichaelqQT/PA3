package com.mfqt.mapeoequipos.domain;

import java.util.List;

public class CsvExporter {

    public static String toCsv(List<Registro> registros) {
        StringBuilder sb = new StringBuilder();

        sb.append("ITEM,N° EQUIPO,COMPONENTES/ACCESORIOS/CONSUMIBLES,SUSTENTO,CANTIDAD,MARCA,MODELO,SERIE,AÑO FABRICACIÓN,PROCEDENCIA,LOTE,AMBIENTE,PRECIO,OBS EQUIPO,OBS FFTT\n");

        for (Registro r : registros) {
            sb.append(r.item).append(",")
                    .append(r.numeroEquipo).append(",")
                    .append(r.componente).append(",")
                    .append(r.sustento).append(",")
                    .append(r.cantidad != null ? r.cantidad : "").append(",")
                    .append(r.marca).append(",")
                    .append(r.modelo).append(",")
                    .append(r.serie).append(",")
                    .append(r.anioFabricacion).append(",")
                    .append(r.procedencia).append(",")
                    .append(r.lote).append(",")
                    .append(r.ambiente).append(",")
                    .append(r.precio).append(",")
                    .append(r.obsEquipo).append(",")
                    .append(r.obsFftt)
                    .append("\n");
        }

        return sb.toString();
    }
}
