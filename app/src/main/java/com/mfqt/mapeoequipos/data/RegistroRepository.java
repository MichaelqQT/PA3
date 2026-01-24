package com.mfqt.mapeoequipos.data;

import com.mfqt.mapeoequipos.domain.Registro;
import java.util.ArrayList;
import java.util.List;

public class RegistroRepository {
    private final List<Registro> registros = new ArrayList<>();

    public void add(Registro r) {
        registros.add(r);
    }

    public List<Registro> getAll() {
        return new ArrayList<>(registros);
    }
}
