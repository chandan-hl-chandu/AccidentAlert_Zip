package com.example.accident;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;
import java.util.List;

public interface ApiService {
    @GET("api/accidents")
    Call<List<Accident>> getAccidents();

    @POST("api/accidents")
    Call<String> reportAccident(@Query("lat") double lat, @Query("lng") double lng);
}
