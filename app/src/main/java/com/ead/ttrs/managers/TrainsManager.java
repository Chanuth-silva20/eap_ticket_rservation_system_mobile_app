package com.ead.ttrs.managers;

import android.util.Log;

import com.ead.ttrs.models.train.TrainDao;
import com.ead.ttrs.models.train.TrainDto;
import com.ead.ttrs.models.train.TrainEntity;
import com.ead.ttrs.models.train.TrainResponse;
import com.ead.ttrs.models.train.TrainService;
import com.ead.ttrs.utilities.MainThreadHelper;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import retrofit2.Response;

public class TrainsManager {
    private static TrainsManager singleton;
    private DatabaseManager databaseManager;
    private TrainService trainService;

    public static TrainsManager getInstance(){
        if (singleton == null)
            singleton = new TrainsManager();
        return singleton;
    }

    private TrainsManager(){
        databaseManager = DatabaseManager.getInstance();
        trainService = NetworkManager.getInstance().createService(TrainService.class);
    }

    /**
     * Check if the local db has any trains, if so return them. Otherwise,
     * fetch new list from the server.
     */
    public void getTrains(Consumer<List<TrainEntity>> onTrainsLoaded, Consumer<String> onError) {

        new Thread(() -> {
            TrainDao dao = databaseManager.db().trainDao();
            List<TrainEntity> dbTrains = dao.getAll();

            if (dbTrains != null && dbTrains.size() > 0){
                MainThreadHelper.onMainThread(() -> onTrainsLoaded.accept(dbTrains));
            }
            else{
                // TODO: Consume the API, store the trains locally, and call onTrainsLoaded

                if (!NetworkManager.getInstance().isNetworkAvailable()){
                    MainThreadHelper.onMainThread(() -> onError.accept("No internet connection"));
                }

                getTrainsFromServer(
                        serverTrains -> {
                            saveTrainsInServer(serverTrains);
                            List<TrainEntity> allTrains = dao.getAll();
                            MainThreadHelper.onMainThread(() -> onTrainsLoaded.accept(allTrains));
                        },
                        error -> MainThreadHelper.onMainThread(() -> onError.accept(error))
                );

            }

        }).start();
    }


    private void getTrainsFromServer(Consumer<List<TrainDto>> onTrainsLoaded, Consumer<String> onError) {
        if (!NetworkManager.getInstance().isNetworkAvailable()){
            onError.accept("No internet connection");
            return;
        }

        try{
            Response<TrainResponse> response = trainService.trains().execute();
            TrainResponse trainResponse = response.body();

            if (trainResponse.success){
                onTrainsLoaded.accept(trainResponse.trains);
            }
            else{
                onError.accept("Retrieving trains list from server failed");
            }
        }
        catch(Exception e){
            Log.d("Error", e.toString());
            onError.accept("Unknown error while receiving train list from server");
        }
    }


    private void saveTrainsInServer(List<TrainDto> serverTrains){
        databaseManager.db().trainDao().removeAll();

        List<TrainEntity> tempEntities = new ArrayList<>();
        for(TrainDto t : serverTrains){
            tempEntities.add(TrainEntity.fromDto(t));
        }

        databaseManager.db().trainDao().insertAll(tempEntities);
    }

}
