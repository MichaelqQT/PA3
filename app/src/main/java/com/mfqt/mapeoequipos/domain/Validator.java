package com.mfqt.mapeoequipos.domain;

import java.util.regex.Pattern;

public class Validator {
    private Validator() {}

    private static final Pattern ITEM_PATTERN = Pattern.compile("^[A-Z]-\\d+[A-Za-z0-9-]*$");

    public static void validarItem(String item) {
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("El ITEM no puede estar vacío");
        }
        String up = item.trim().toUpperCase();
        if (!ITEM_PATTERN.matcher(up).matches()) {
            throw new IllegalArgumentException("Formato de ITEM inválido (ej: D-99)");
        }
    }

    public static void validarDescripcion(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía");
        }
    }

    public static Integer parseCantidad(String texto) {
        if (texto == null) return null;
        String t = texto.trim();
        if (t.isEmpty()) return null;

        Integer n;
        try {
            n = Integer.parseInt(t);
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Cantidad inválida");
        }
        if (n <= 0) throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        return n;
    }
}
