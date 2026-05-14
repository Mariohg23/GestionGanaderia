package com.ganaderia.app.db;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.ganaderia.app.model.Parcela;
import java.util.List;

@Dao
public interface ParcelaDao {

    @Insert
    void insert(Parcela parcela);

    @Update
    void update(Parcela parcela);

    @Query("DELETE FROM parcela WHERE id_parcela = :parcelaId")
    void delete(int parcelaId);

    @Query("SELECT * FROM parcela ORDER BY nombre ASC")
    LiveData<List<Parcela>> getAllParcelas();
}
