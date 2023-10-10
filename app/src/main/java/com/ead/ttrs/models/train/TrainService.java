package com.ead.ttrs.models.train;

import retrofit2.Call;
import retrofit2.http.GET;

public interface TrainService {
    @GET("trains")
    Call<TrainResponse> trains();

}
