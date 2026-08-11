package com.game.rdiamondgame.api;

import com.game.rdiamondgame.model.CreditModel;
import com.game.rdiamondgame.model.UserModel;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface UserApiService {


    //api http method
    //input : argument
    //output : response : return type

    @POST("auth/signup")
    Call<Object> signup(@Body UserModel userRequest);

    @POST("auth/login")
    Call<Object> login(@Body UserModel userRequest);

    @GET("users/leaderboard")
    Call<Object> leaderboard();

    @PUT("users/credit/{userId}")
    Call<Object> updateCredit(@Body CreditModel creditModel);

}
