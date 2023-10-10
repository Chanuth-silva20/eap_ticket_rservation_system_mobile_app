package com.ead.ttrs.models.train;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import com.ead.ttrs.utilities.DatabaseTypeConverters;

import java.util.Date;

@Entity
public class TrainEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String trainName;
    public String trainNo;
    public String availableClasses;
    public String startStation;
    public String endStation;

    @ColumnInfo(name = "arrivalTime")
    @TypeConverters({DatabaseTypeConverters.class})
    public Date arrivalTime;

    @ColumnInfo(name = "departureTime")
    @TypeConverters({DatabaseTypeConverters.class})
    public Date departureTime;

    public TrainStatus status;

    public static TrainEntity fromDto(TrainDto dto){
        TrainEntity entity = new TrainEntity();
        entity.id = 0; // room db will autogenerate for us after insert()
        entity.trainName = dto.trainName;
        entity.trainNo = dto.trainNo;
        entity.availableClasses = dto.availableClasses;
        entity.startStation = dto.startStation;
        entity.endStation = dto.endStation;
        entity.arrivalTime = DatabaseTypeConverters.fromTimestamp(dto.arrivalTime);
        entity.departureTime = DatabaseTypeConverters.fromTimestamp(dto.departureTime);
        entity.status = TrainStatus.PENDING; // set default state
        return entity;
    }

    public String getDateAsString(Date date){
        return date == null ? null : DatabaseTypeConverters.dateToString(date);
    }

}
