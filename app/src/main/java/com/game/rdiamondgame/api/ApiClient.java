package com.game.rdiamondgame.api;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {

    //server?
    //api url
   static String API_URL = "http://server-url/api/";

    private static Retrofit retrofit;


    public static Retrofit getRetrofit() {
        if(retrofit ==null){
            retrofit = new Retrofit.Builder().baseUrl(API_URL).addConverterFactory(GsonConverterFactory.create()).build();
        }
        return retrofit;
    }
}
