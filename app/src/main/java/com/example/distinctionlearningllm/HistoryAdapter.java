package com.example.distinctionlearningllm;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {

    //Create fields to store the history and current fragment
    private List<HistoryClass> history;
    private Fragment fragment;
    public HistoryAdapter(List<HistoryClass> history, Fragment fragment) {
        this.history = history;
        this.fragment = fragment;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        //Get the UI elements
        TextView answerTextView1, answerTextView2, answerTextView3, answerTextView4, answerStatusTextView1, answerStatusTextView2, answerStatusTextView3, answerStatusTextView4, questionTextView;
        public ViewHolder(View view) {
            super(view);
            questionTextView = view.findViewById(R.id.questionTextView);
            answerTextView1 = view.findViewById(R.id.answerTextView1);
            answerTextView2 = view.findViewById(R.id.answerTextView2);
            answerTextView3 = view.findViewById(R.id.answerTextView3);
            answerTextView4 = view.findViewById(R.id.answerTextView4);

            answerStatusTextView1 = view.findViewById(R.id.answerStatusTextView1);
            answerStatusTextView2 = view.findViewById(R.id.answerStatusTextView2);
            answerStatusTextView3 = view.findViewById(R.id.answerStatusTextView3);
            answerStatusTextView4 = view.findViewById(R.id.answerStatusTextView4);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.history_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        //Get history item
        HistoryClass historyItem = history.get(position);

        //Set question and answers
        holder.questionTextView.setText(historyItem.questionBody);

        holder.answerTextView1.setText(historyItem.answer0);
        holder.answerTextView2.setText(historyItem.answer1);
        holder.answerTextView3.setText(historyItem.answer2);
        holder.answerTextView4.setText(historyItem.answer3);

        //show the users answer in red (if they got it correct it'll be overwritten anyway)
        switch (historyItem.userAnswerIndex) {
            case 0:
                holder.answerStatusTextView1.append(" - Your answer");
                holder.answerStatusTextView1.setTextColor(Color.RED);
                break;

            case 1:
                holder.answerStatusTextView2.append(" - Your answer");
                holder.answerStatusTextView2.setTextColor(Color.RED);
                break;

            case 2:
                holder.answerStatusTextView3.append(" - Your answer");
                holder.answerStatusTextView3.setTextColor(Color.RED);
                break;

            case 3:
                holder.answerStatusTextView4.append(" - Your answer");
                holder.answerStatusTextView4.setTextColor(Color.RED);
                break;
        }

        //Show correct answer in green and bold
        switch (historyItem.correctAnswerIndex) {

            case 0:
                holder.answerStatusTextView1.append(" - Correct answer");
                holder.answerStatusTextView1.setTextColor(Color.GREEN);
                holder.answerStatusTextView1.setTypeface(null, Typeface.BOLD);
                break;

            case 1:
                holder.answerStatusTextView2.append(" - Correct answer");
                holder.answerStatusTextView2.setTextColor(Color.GREEN);
                holder.answerStatusTextView2.setTypeface(null, Typeface.BOLD);
                break;

            case 2:
                holder.answerStatusTextView3.append(" - Correct answer");
                holder.answerStatusTextView3.setTextColor(Color.GREEN);
                holder.answerStatusTextView3.setTypeface(null, Typeface.BOLD);
                break;

            case 3:
                holder.answerStatusTextView4.append(" - Correct answer");
                holder.answerStatusTextView4.setTextColor(Color.GREEN);
                holder.answerStatusTextView4.setTypeface(null, Typeface.BOLD);
                break;
        }


    }

    @Override
    public int getItemCount() {
        return history.size();
    }
}