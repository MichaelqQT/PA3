package com.mfqt.mapeoequipos.data.db.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.mfqt.mapeoequipos.data.db.entity.RegistroEntity;

import java.util.List;

@Dao
public interface RegistroDao {

    @Insert
    long insert(RegistroEntity entity);

    @Query("SELECT * FROM registros ORDER BY id DESC")
    List<RegistroEntity> getAll();

    @Query("DELETE FROM registros")
    void deleteAll();
}
