package com.ead.ttrs.models.database;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.ead.ttrs.models.train.TrainDao;
import com.ead.ttrs.models.train.TrainEntity;
import com.ead.ttrs.utilities.DatabaseTypeConverters;

@Database(entities = {TrainEntity.class}, version = 1)
@TypeConverters({DatabaseTypeConverters.class})

public abstract class AppDatabase extends RoomDatabase {
    public abstract TrainDao trainDao();
}
