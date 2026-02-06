package com.mfqt.mapeoequipos.data;

import android.content.Context;

import com.mfqt.mapeoequipos.data.db.AppDatabase;
import com.mfqt.mapeoequipos.data.db.dao.RegistroDao;
import com.mfqt.mapeoequipos.data.db.entity.RegistroEntity;
import com.mfqt.mapeoequipos.domain.Registro;

import java.util.ArrayList;
import java.util.List;

public class RegistroRepository implements IRegistroRepository {

    private static RegistroRepository instance;

    private final RegistroDao dao;

    private RegistroRepository(Context context) {
        dao = AppDatabase.getInstance(context).registroDao();
    }

    // ✅ Ahora requiere Context para inicializar Room
    public static synchronized RegistroRepository getInstance(Context context) {
        if (instance == null) {
            instance = new RegistroRepository(context.getApplicationContext());
        }
        return instance;
    }

    public void add(Registro r) {
        RegistroEntity e = toEntity(r);
        dao.insert(e);
    }

    public List<Registro> getAll() {
        List<RegistroEntity> entities = dao.getAll();
        List<Registro> salida = new ArrayList<>();
        for (RegistroEntity e : entities) {
            salida.add(toDomain(e));
        }
        return salida;
    }

    public void deleteAll() {
        dao.deleteAll();
    }

    // ----------------- MAPPERS (ORM) -----------------

    private RegistroEntity toEntity(Registro r) {
        RegistroEntity e = new RegistroEntity();
        e.item = r.item;
        e.numeroEquipo = r.numeroEquipo;
        e.componente = r.componente;
        e.sustento = r.sustento;
        e.cantidad = r.cantidad;
        e.marca = r.marca;
        e.modelo = r.modelo;
        e.serie = r.serie;
        e.anioFabricacion = r.anioFabricacion;
        e.procedencia = r.procedencia;
        e.lote = r.lote;
        e.ambiente = r.ambiente;
        e.precio = r.precio;
        e.obsEquipo = r.obsEquipo;
        e.obsFftt = r.obsFftt;
        return e;
    }

    private Registro toDomain(RegistroEntity e) {
        return new Registro(
                e.item, e.numeroEquipo, e.componente, e.sustento,
                e.cantidad, e.marca, e.modelo, e.serie,
                e.anioFabricacion, e.procedencia, e.lote, e.ambiente,
                e.precio, e.obsEquipo, e.obsFftt
        );
    }
}
