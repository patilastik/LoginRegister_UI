package com.example.indoornavigation.api;

import com.example.indoornavigation.model.User;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {

    @POST("api/auth/register")
    Call<String> registerUser(@Body User user);

    @POST("api/auth/login")
    Call<String> loginUser(@Body User user);
}
