package com.example.distinctionlearningllm;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity
public class HistoryClass {
    //The history class, stores the username who the questions belong to and the contents of the question, its answer, and the users answer

    @PrimaryKey(autoGenerate = true)
    public int id;

    @NonNull
    public String username;
    public String questionBody;

    public String answer0;
    public String answer1;
    public String answer2;
    public String answer3;

    public int correctAnswerIndex;
    public int userAnswerIndex;


    public HistoryClass(
            @NonNull String username, String questionBody, String answer0, String answer1, String answer2, String answer3, int correctAnswerIndex, int userAnswerIndex)
    {
        this.username = username;
        this.questionBody = questionBody;
        this.answer0 = answer0;
        this.answer1 = answer1;
        this.answer2 = answer2;
        this.answer3 = answer3;
        this.correctAnswerIndex = correctAnswerIndex;
        this.userAnswerIndex = userAnswerIndex;
    }
}