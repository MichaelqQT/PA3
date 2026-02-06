package com.mfqt.mapeoequipos.katas;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NormalizarObservacionesKataTest {

    @Test
    void debeEliminarLineasVacias() {
        String input = "\n\nObservación 1\n\n";
        String esperado = "- Observación 1";
        assertEquals(esperado, NormalizarObservacionesKata.normalizar(input));
    }

    @Test
    void debeEliminarLineasSoloGuiones() {
        String input = "-\n--\n- -\nObservación válida\n";
        String esperado = "- Observación válida";
        assertEquals(esperado, NormalizarObservacionesKata.normalizar(input));
    }

    @Test
    void cadaLineaValidaDebeComenzarConGuionEspacio() {
        String input = "Obs A\n- Obs B\n";
        String esperado = "- Obs A\n- Obs B";
        assertEquals(esperado, NormalizarObservacionesKata.normalizar(input));
    }

    @Test
    void debeUnirLineasValidasConSaltoDeLinea() {
        String input = "Primera\n\nSegunda\n";
        String esperado = "- Primera\n- Segunda";
        assertEquals(esperado, NormalizarObservacionesKata.normalizar(input));
    }

    @Test
    void siEntradaEsNull_retornaVacio() {
        assertEquals("", NormalizarObservacionesKata.normalizar(null));
    }

    @Test
    void siEntradaEsSoloEspacios_retornaVacio() {
        assertEquals("", NormalizarObservacionesKata.normalizar("   \n  "));
    }
}
