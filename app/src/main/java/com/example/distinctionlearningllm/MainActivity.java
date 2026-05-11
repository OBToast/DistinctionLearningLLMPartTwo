package com.example.distinctionlearningllm;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.distinctionlearningllm.pay.activity.CheckoutActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        //Ensure preferences are wiped between app closures
        SharedPreferences sharedPreferences = this.getSharedPreferences("session", Context.MODE_PRIVATE);
        sharedPreferences.edit().remove("current_question").apply();
        sharedPreferences.edit().remove("answer_given").apply();
        sharedPreferences.edit().remove("mode").apply();

        //Get the intent data
        Uri data = getIntent().getData();

        //If there is intent data
        if (data != null) {
            //Get the username from the end of the intent
            String username = data.getLastPathSegment();

            //Save the username to sharedpreferences
            sharedPreferences.edit().putString("profile_username", username).apply();

            //Transition fragment to the viewprofile fragment
            ViewProfileFragment fragment = new ViewProfileFragment();
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragmentContainerView, fragment)
                    .commit();
        }

    }
}