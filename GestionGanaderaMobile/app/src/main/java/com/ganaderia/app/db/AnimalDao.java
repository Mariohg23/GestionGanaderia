package com.ganaderia.app.db;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.ganaderia.app.model.Animal;
import java.util.List;

@Dao
public interface AnimalDao {

    @Insert
    void insert(Animal animal);

    @Update
    void update(Animal animal);

    @Query("DELETE FROM animal WHERE crotal = :crotal")
    void delete(String crotal);

    @Query("SELECT * FROM animal ORDER BY nombre ASC")
    LiveData<List<Animal>> getAllAnimales();
    
    @Query("SELECT * FROM animal WHERE id_parcela = :parcelaId")
    LiveData<List<Animal>> getAnimalesByParcela(int parcelaId);
}
