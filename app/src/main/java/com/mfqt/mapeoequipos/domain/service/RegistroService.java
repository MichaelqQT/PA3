package com.mfqt.mapeoequipos.domain.service;

import com.mfqt.mapeoequipos.data.IRegistroRepository;
import com.mfqt.mapeoequipos.domain.Registro;
import com.mfqt.mapeoequipos.domain.Validator;

import java.util.Objects;

public class RegistroService {

    private final IRegistroRepository repository;

    public RegistroService(IRegistroRepository repository) {
        this.repository = Objects.requireNonNull(repository);
    }

    public void registrar(Registro registro) {

        Objects.requireNonNull(registro, "Registro nulo");

        Validator.validarItem(registro.item);
        Validator.validarDescripcion(registro.componente);

        repository.add(registro);
    }
}
