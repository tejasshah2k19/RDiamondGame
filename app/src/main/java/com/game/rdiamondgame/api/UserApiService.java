package com.game.rdiamondgame.api;

import com.game.rdiamondgame.model.UserModel;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface UserApiService {


    //api http method
    //input : argument
    //output : response : return type

    @POST("auth/signup")
    Call<Object> signup(@Body UserModel userRequest);

}
