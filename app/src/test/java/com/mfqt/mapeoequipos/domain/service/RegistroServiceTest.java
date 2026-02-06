package com.mfqt.mapeoequipos.domain.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mfqt.mapeoequipos.data.IRegistroRepository;
import com.mfqt.mapeoequipos.domain.Registro;

import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

class RegistroServiceTest {

    // Fake repository para TDD (sin Room, sin Android)
    static class FakeRegistroRepository implements IRegistroRepository {

        boolean guardado = false;

        @Override
        public void add(Registro r) {
            guardado = true;
        }

        @Override
        public List<Registro> getAll() {
            return Collections.emptyList();
        }
    }

    @Test
    void debeRegistrarRegistroValido() {

        FakeRegistroRepository repo = new FakeRegistroRepository();
        RegistroService service = new RegistroService(repo);

        Registro r = new Registro(
                "D-99",
                "1001",
                "Monitor ECG",
                "OK",
                1,
                "Mindray",
                "N19",
                "SN01",
                "2024",
                "Compra",
                "L1",
                "UCI",
                "5000",
                "",
                ""
        );

        assertDoesNotThrow(() -> service.registrar(r));
        assertTrue(repo.guardado);
    }

    @Test
    void noDebeRegistrarSiItemEsInvalido() {

        FakeRegistroRepository repo = new FakeRegistroRepository();
        RegistroService service = new RegistroService(repo);

        Registro r = new Registro(
                "d99",
                "1001",
                "Monitor ECG",
                "OK",
                1,
                "Mindray",
                "N19",
                "SN01",
                "2024",
                "Compra",
                "L1",
                "UCI",
                "5000",
                "",
                ""
        );

        assertThrows(IllegalArgumentException.class, () -> service.registrar(r));
        assertFalse(repo.guardado);
    }
}
