package com.example.final_project;

import android.os.Bundle;
import android.widget.GridView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class StationaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stationary);

        ArrayList<Stationary> stationaryList = new ArrayList<>();
        stationaryList.add(new Stationary("Spiral Notebook 3-Pack", 8.99, 12));
        stationaryList.add(new Stationary("Gel Pen Set (12)", 6.75, 20));

        GridView gvStationary = findViewById(R.id.gvStationary);
        StationaryAdapter adapter = new StationaryAdapter(this, stationaryList);
        gvStationary.setAdapter(adapter);
    }
}