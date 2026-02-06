package com.mfqt.mapeoequipos.data;

import com.mfqt.mapeoequipos.domain.Registro;

import java.util.List;

public interface IRegistroRepository {

    void add(Registro r);

    List<Registro> getAll();
}

