package com.game.rdiamondgame.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.game.rdiamondgame.R;
import com.game.rdiamondgame.api.ApiClient;
import com.game.rdiamondgame.api.UserApiService;
import com.game.rdiamondgame.model.UserModel;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SignupActivity extends AppCompatActivity {

    //GUI
    EditText edtFirstName;
    EditText edtLastName;
    EditText edtEmail;
    EditText edtPassword;
    Button btnSubmit;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //obj = gui = bind
        edtFirstName = findViewById(R.id.et_first_name);
        edtLastName = findViewById(R.id.et_last_name);
        edtEmail = findViewById(R.id.et_email);
        edtPassword = findViewById(R.id.et_password);
        btnSubmit = findViewById(R.id.btn_signup);


        //click button
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String firstName = edtFirstName.getText().toString();
                String lastName = edtLastName.getText().toString();
                String email = edtEmail.getText().toString();
                String password =edtPassword.getText().toString();

                //validation

                //api call
                //Retrofit

                //model
                UserModel userModel = new UserModel();
                userModel.setFirstName(firstName);
                userModel.setLastName(lastName);
                userModel.setEmail(email);
                userModel.setPassword(password);
                userModel.setCredit(5000);//first signup bonus

                //apiService - using Retrofit
                UserApiService apiService  = ApiClient.getRetrofit().create(UserApiService.class);

                Log.i("SignupActivity","api calling ");
                //call api
                apiService.signup(userModel).enqueue(new Callback<Object>() {
                    @Override
                     public void onResponse(Call<Object> call, Response<Object> response) {
                        if(response.isSuccessful()){
                            Toast.makeText(SignupActivity.this,"Signup done",Toast.LENGTH_LONG).show();
                            //Intenet -> Login
                            Log.i("SignupActivity","Signup success");
                            Intent intent  = new Intent(getApplicationContext(),LoginActivity.class);
                            startActivity(intent);
                        }
                        Log.i("SignupActivity","onResponse"+response.code());

                        if(response.code() == 400){
                            Toast.makeText(SignupActivity.this,"Email already exists",Toast.LENGTH_LONG).show();

                        }

                    }

                    @Override
                    public void onFailure(Call<Object> call, Throwable throwable) {
                        //
                        Log.i("SignupActivity","Signup fail");
                        Log.i("SignupActivity",throwable.getMessage());
                    }
                });








                //Volley
                //HttpURLConnection


            }
        });


    }


    //api call

}