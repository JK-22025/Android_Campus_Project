package com.example.final_project;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class Buyer extends AppCompatActivity {

    TextView tvGreeting;
    EditText etSearch;
    ImageButton IBStation, IBbags, IbDesk, IbStudy;

    // Featured products
    ImageButton btnBook, btnLamp, btnLaptop, btnProduct4;

    // Bottom menu
    BottomNavigationView bottomNav;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_buyer);
        tvGreeting = findViewById(R.id.tvGreeting);
        etSearch = findViewById(R.id.etSearch);

        IBStation = findViewById(R.id.IBStation);
        IBbags = findViewById(R.id.IBbags);
        IbDesk = findViewById(R.id.IbDesk);
        IbStudy = findViewById(R.id.IbStudy);

        btnBook = findViewById(R.id.btnBook);
        btnLamp = findViewById(R.id.btnLamp);
        btnLaptop = findViewById(R.id.btnLaptop);
        btnProduct4 = findViewById(R.id.btnProduct4);

        bottomNav = findViewById(R.id.bottomNav);

        IBStation.setOnClickListener(v ->
                startActivity(new Intent(Buyer.this, StationaryActivity.class)));
        IBbags.setOnClickListener(v ->
                startActivity(new Intent(Buyer.this, ActivityBags.class)));
        IbDesk.setOnClickListener(v ->
                startActivity(new Intent(Buyer.this, ActivityDesk.class)));
        IbStudy.setOnClickListener(v ->
                startActivity(new Intent(Buyer.this, ActivityDesk.class)));

    }
}