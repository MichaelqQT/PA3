package com.mfqt.mapeoequipos.domain;

public class Validator {

    public static void validarItem(String item) {
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo ITEM es obligatorio");
        }
        if (!item.matches("^[A-Z]-\\d{2,4}$")) {
            throw new IllegalArgumentException("Formato de ITEM inválido (ej: D-99)");
        }
    }

    public static void validarDescripcion(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía");
        }
        if (descripcion.length() < 3) {
            throw new IllegalArgumentException("La descripción es muy corta");
        }
    }

    public static int parseCantidad(String cantidadTexto) {
        if (cantidadTexto == null || cantidadTexto.trim().isEmpty()) {
            throw new IllegalArgumentException("La cantidad es obligatoria");
        }
        try {
            int cantidad = Integer.parseInt(cantidadTexto.trim());
            if (cantidad <= 0) {
                throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
            }
            return cantidad;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Cantidad inválida. Debe ser un número entero.");
        }
    }
}
