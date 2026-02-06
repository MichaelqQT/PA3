package com.mfqt.mapeoequipos.domain;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ValidatorTest {

    @Test
    void testItemValido() {
        assertDoesNotThrow(() -> Validator.validarItem("D-99"));
        assertDoesNotThrow(() -> Validator.validarItem("T-123"));
    }

    @Test
    void testItemInvalido() {
        Exception ex = assertThrows(IllegalArgumentException.class, () -> Validator.validarItem("d99"));
        assertEquals("Formato de ITEM inválido (ej: D-99)", ex.getMessage());
    }

    @Test
    void testDescripcionValida() {
        assertDoesNotThrow(() -> Validator.validarDescripcion("Monitor ECG"));
    }

    @Test
    void testDescripcionMuyCorta() {
        Exception ex = assertThrows(IllegalArgumentException.class, () -> Validator.validarDescripcion("ok"));
        assertEquals("La descripción es muy corta", ex.getMessage());
    }

    @Test
    void testParseCantidadCorrecta() {
        assertEquals(5, Validator.parseCantidad("5"));
    }

    @Test
    void testParseCantidadInvalida() {
        Exception ex = assertThrows(IllegalArgumentException.class, () -> Validator.parseCantidad("cero"));
        assertEquals("Cantidad inválida. Debe ser un número entero.", ex.getMessage());
    }

    @Test
    void testParseCantidadNegativa() {
        Exception ex = assertThrows(IllegalArgumentException.class, () -> Validator.parseCantidad("-1"));
        assertEquals("La cantidad debe ser mayor que cero", ex.getMessage());
    }
}
