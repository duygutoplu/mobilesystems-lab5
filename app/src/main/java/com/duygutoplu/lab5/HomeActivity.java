package com.duygutoplu.lab5;

/*
 * Name: Duygu Toplu
 * Student ID: 57206
 * Lab: 5
 * Course: Introduction to Mobile Systems
 */

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Start screen with a short how-to and the Play button that launches the maze.
 */
public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        findViewById(R.id.playButton).setOnClickListener(v ->
                startActivity(new Intent(this, PlayActivity.class)));
    }
}
