package com.ganaderia.app.db;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import com.ganaderia.app.model.Animal;
import com.ganaderia.app.model.Parcela;

@Database(entities = {Animal.class, Parcela.class}, version = 1, exportSchema = false)
@TypeConverters({Converters.class})
public abstract class GanaderiaRoomDatabase extends RoomDatabase {

    public abstract AnimalDao animalDao();
    public abstract ParcelaDao parcelaDao();

    private static volatile GanaderiaRoomDatabase INSTANCE;

    public static GanaderiaRoomDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (GanaderiaRoomDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            GanaderiaRoomDatabase.class, "ganaderia_database")
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
