package com.ead.ttrs.models.train;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface TrainDao {
    @Query("SELECT * FROM TrainEntity")
    List<TrainEntity> getAll();

    @Insert
    void insertAll(List<TrainEntity> trains);

    @Update
    void update(TrainEntity task);

    @Query("DELETE FROM TrainEntity")
    void removeAll();

}
