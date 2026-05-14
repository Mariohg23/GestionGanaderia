package com.ganaderia.app.db.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import com.ganaderia.app.model.Animal;
import java.util.List;

@Dao
public interface AnimalDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insert(Animal animal);

    @Query("DELETE FROM animal")
    void deleteAll();

    @Query("SELECT * FROM animal ORDER BY nombre ASC")
    LiveData<List<Animal>> getAllAnimales();
    
    @Query("SELECT * FROM animal WHERE id_parcela = :idParcela ORDER BY nombre ASC")
    LiveData<List<Animal>> getAnimalesByParcela(int idParcela);
}
