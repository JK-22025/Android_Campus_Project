package com.example.final_project;

import android.os.Bundle;
import android.widget.GridView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class ActivityBags extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bags);

        ArrayList<Bags> bagsList = new ArrayList<>();
        bagsList.add(new Bags("Laptop Backpack", 39.00, 5));

        GridView gvBags = findViewById(R.id.gvBags);
        BagsAdapter adapter = new BagsAdapter(this, bagsList);
        gvBags.setAdapter(adapter);
    }
}