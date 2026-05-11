package com.example.distinctionlearningllm;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface HistoryDao {
    @Insert
    void insert(HistoryClass history);

    //Get the users history
    @Query("SELECT * FROM HistoryClass WHERE username = :username")
    List<HistoryClass> getHistory(String username);
}
