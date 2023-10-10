package com.ead.ttrs.managers;

import androidx.room.Room;

import com.ead.ttrs.models.database.AppDatabase;

public class DatabaseManager {
    private static DatabaseManager singleton;
    private final String databaseName = "TRMS";
    private ContextManager contextManager;
    private AppDatabase database;
    public static DatabaseManager getInstance(){
        if (singleton == null)
            singleton = new DatabaseManager();
        return singleton;
    }

    private DatabaseManager(){
        contextManager = ContextManager.getInstance();
        database = Room.databaseBuilder(
                contextManager.getApplicationContext(),
                AppDatabase.class,
                databaseName).build();
    }

    public AppDatabase db(){
        return database;
    }

}
