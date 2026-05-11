package com.example.distinctionlearningllm.oldStuff;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.room.Room;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.example.distinctionlearningllm.AppDatabase;
import com.example.distinctionlearningllm.R;

public class UpgradeFragment extends Fragment {



    @Override
    public void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {




        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_upgrade, container, false);

        AppDatabase db = Room.databaseBuilder(getContext(), AppDatabase.class, "account-database").allowMainThreadQueries().build();

        SharedPreferences sharedPreferences = requireContext().getSharedPreferences("session", Context.MODE_PRIVATE);
        String user = sharedPreferences.getString("current_user", "user");


        Button backButton = view.findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> {
                    getParentFragmentManager().popBackStack();
                }
        );

        return view;
    }


}
