package com.example.final_project;

import android.os.Bundle;
import android.widget.GridView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ActivityStudy extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_study);

        ArrayList<Study> studyList = new ArrayList<>();
        studyList.add(new Study("Study Planner 2027", 12.00, 10));

        GridView gvStudy = findViewById(R.id.gvStudy);
        StudyAdapter adapter = new StudyAdapter(this, studyList);
        gvStudy.setAdapter(adapter);
    }
}