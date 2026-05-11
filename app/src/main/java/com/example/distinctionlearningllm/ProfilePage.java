package com.example.distinctionlearningllm;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.room.Room;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.distinctionlearningllm.pay.activity.CheckoutActivity;

public class ProfilePage extends Fragment {



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_profile_page, container, false);

        //Get the database
        AppDatabase db = Room.databaseBuilder(getContext(), AppDatabase.class, "account-database").allowMainThreadQueries().build();

        //Get the current user
        SharedPreferences sharedPreferences = requireContext().getSharedPreferences("session", Context.MODE_PRIVATE);
        String user = sharedPreferences.getString("current_user", "user");

        //Set the value of all fields to relevant data from the db
        TextView usernameTextView = view.findViewById(R.id.usernameTextView);
        usernameTextView.setText(user);

        TextView emailTextView = view.findViewById(R.id.emailTextView);
        emailTextView.setText(db.accountDao().getEmail(user));

        TextView totalQuestionsTextView = view.findViewById(R.id.totalQuestionsTextView);
        Integer totalQuestions = db.accountDao().getTotalQuestions(user);
        totalQuestionsTextView.setText(totalQuestions.toString());

        TextView correctAnswersTextView = view.findViewById(R.id.correctAnswersTextView);
        Integer totalCorrectQuestions = db.accountDao().getCorrectQuestions(user);
        correctAnswersTextView.setText(totalCorrectQuestions.toString());

        //Calculate the correct questions for the incorrect questions
        TextView incorrectAnswersTextView = view.findViewById(R.id.incorrectAnswersTextView);
        incorrectAnswersTextView.setText(String.valueOf(totalQuestions - totalCorrectQuestions));

        TextView accountTypeTextview = view.findViewById(R.id.accountTypeTextView);
        accountTypeTextview.setText(db.accountDao().getAccountType(user));

        //Set the upgrade button to change activity
        Button upgradeButton = view.findViewById(R.id.proButton);
        upgradeButton.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), CheckoutActivity.class);
            startActivity(intent);
                            }
        );

        //Bind the history button to the history fragment
        Button historyButton = view.findViewById(R.id.historyButton);
        historyButton.setOnClickListener(v -> {
            getParentFragmentManager().beginTransaction().replace(R.id.fragmentContainerView, new HistoryFragment()).addToBackStack(null).commit();
                }
        );

        //Bind the back button
        Button backButton = view.findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> {
            getParentFragmentManager().popBackStack();
                }
        );

        //Bind the share button
        Button shareButton = view.findViewById(R.id.shareButton);
        shareButton.setOnClickListener(v -> {
            //Create a new string with a 'link' to their profile
            String profileLink = "distinctionlearning://profile/" + user;

            //Get their clipboard
            ClipboardManager clipboard = (ClipboardManager) requireContext().getSystemService(Context.CLIPBOARD_SERVICE);

            //Save the link to their clipboard
            ClipData clip = ClipData.newPlainText("Profile Link", profileLink);
            clipboard.setPrimaryClip(clip);

            //Display confirm message
            Toast.makeText(getContext(), "Profile link copied", Toast.LENGTH_SHORT).show();
        } );
        return view;
    }
}