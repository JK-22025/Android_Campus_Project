package com.example.final_project;

import android.os.Bundle;
import android.widget.GridView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ActivityDesk extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_desk);

        ArrayList<Desk> deskList = new ArrayList<>();
        deskList.add(new Desk("LED Desk Lamp", 24.50, 8));

        GridView gvDesk = findViewById(R.id.gvDesk);
        DeskAdapter adapter = new DeskAdapter(this, deskList);
        gvDesk.setAdapter(adapter);
    }
}