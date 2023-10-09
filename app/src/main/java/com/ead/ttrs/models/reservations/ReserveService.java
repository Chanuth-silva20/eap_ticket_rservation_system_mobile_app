package com.ead.ttrs.models.reservations;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.GET;

public interface LoginService {
    @GET("getreservation")
    Call<ReserveResponse> GetReserve(
            @Body ReserveRequestBody request);

    @POST("postreservation")
    Call<ReserveResponse> PostReserve(
            @Body ReserveRequestBody request);
}
