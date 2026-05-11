package com.example.distinctionlearningllm;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

@Dao
public interface AccountDao {
    @Insert
    void newAccount(UserAccount account);

    //Query to check if an account is already in the database
    @Query("SELECT 1 FROM UserAccount WHERE username = :username")
    boolean doesUsernameExist(String username);

    //Login query, check if the username and password are correct
    @Query("SELECT 1 FROM UserAccount WHERE username = :username AND password = :password")
    boolean attemptLogin(String username, String password);

    @Query("SELECT email FROM UserAccount WHERE username = :username")
    String getEmail(String username);

    @Query("SELECT totalQuestions FROM UserAccount WHERE username = :username")
    Integer getTotalQuestions(String username);

    @Query("SELECT totalCorrectQuestions FROM UserAccount WHERE username = :username")
    Integer getCorrectQuestions(String username);

    @Query("SELECT accountType FROM UserAccount WHERE username = :username")
    String getAccountType(String username);

    @Query("UPDATE UserAccount SET totalQuestions = :totalQuestions WHERE username = :username")
    void updateTotalQuestions(String username, int totalQuestions);

    @Query("UPDATE UserAccount SET totalCorrectQuestions = :totalCorrectQuestions WHERE username = :username")
    void updateCorrectQuestions(String username, int totalCorrectQuestions);
}

