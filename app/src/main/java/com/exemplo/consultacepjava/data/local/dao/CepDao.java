package com.exemplo.consultacepjava.data.local.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.exemplo.consultacepjava.data.local.model.CepEntity;

import java.util.List;

@Dao
public interface CepDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertCep(CepEntity cepEntity);

    @Delete
    void deleteCep(CepEntity cepEntity);

    @Query("SELECT * FROM ceps ORDER BY cep DESC")
    List<CepEntity> getAllCeps();
}