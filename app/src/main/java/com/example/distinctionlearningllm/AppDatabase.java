package com.example.distinctionlearningllm;

import androidx.room.Database;
import androidx.room.RoomDatabase;

//The database that stores user accounts and their history of questions and answers
@Database(entities = {UserAccount.class, HistoryClass.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract AccountDao accountDao();
    public abstract HistoryDao historyDao();
}

