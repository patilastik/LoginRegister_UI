package com.example.indoornavigation;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.indoornavigation.api.ApiClient;
import com.example.indoornavigation.api.ApiService;
import com.example.indoornavigation.model.User;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CreateAccount extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_create_account); // Links with respective xml file
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button createBtn = findViewById(R.id.loginButton);
        EditText user = findViewById(R.id.userNameBox);
        EditText pass = findViewById(R.id.passwordBox);

        createBtn.setOnClickListener(v -> {
            String u = user.getText().toString();
            String p = pass.getText().toString();

            User newUser = new User(u, p);

            ApiService api = ApiClient.getClient().create(ApiService.class);
            api.registerUser(newUser).enqueue(new Callback<String>() {
                @Override
                public void onResponse(Call<String> call, Response<String> response) {
                    Toast.makeText(CreateAccount.this, response.body(), Toast.LENGTH_SHORT).show();
                }

                @Override
                public void onFailure(Call<String> call, Throwable t) {
                    Toast.makeText(CreateAccount.this, "Server error", Toast.LENGTH_SHORT).show();
                }
            });
        });

    } // onCreate() ends here
}