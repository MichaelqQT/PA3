package com.mfqt.mapeoequipos.katas;

import java.util.ArrayList;
import java.util.List;

public class NormalizarObservacionesKata {

    private NormalizarObservacionesKata() {
    }

    public static String normalizar(String texto) {

        if (texto == null || texto.trim().isEmpty()) {
            return "";
        }

        String[] lineas = texto.split("\\r?\\n");
        List<String> utiles = new ArrayList<>();

        for (String linea : lineas) {
            String normalizada = normalizarLinea(linea);
            if (normalizada != null) {
                utiles.add(normalizada);
            }
        }

        return String.join("\n", utiles);
    }

    private static String normalizarLinea(String linea) {

        if (linea == null) return null;

        String t = linea.trim();
        if (t.isEmpty()) return null;

        // eliminar líneas que solo tienen guiones: "-", "--", "- -"
        String sinEspacios = t.replace(" ", "");
        if (sinEspacios.matches("-+")) return null;

        // asegurar que inicie con "- "
        if (!t.startsWith("-")) {
            return "- " + t;
        }

        if (t.startsWith("- ")) {
            return t;
        }

        return "- " + t.substring(1).trim();
    }
}
