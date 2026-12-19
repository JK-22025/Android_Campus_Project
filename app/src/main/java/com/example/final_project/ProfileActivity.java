package com.example.final_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class ProfileActivity extends AppCompatActivity {
TextView tvProfileName, tvProfileEmail, tvOC, tvIntials;
LinearLayout rowOrderHistory, rowLogout;
FirebaseAuth firebaseAuth;
DatabaseReference databaseOrders;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);
        tvIntials = findViewById(R.id.tvInitials);
        tvProfileName = findViewById(R.id.tvProfileName);
        tvProfileEmail = findViewById(R.id.tvProfileEmail);
        rowOrderHistory = findViewById(R.id.rowOrderHistory);
        rowLogout = findViewById(R.id.rowLogout);
        tvOC = findViewById(R.id.tvOrderCount);
        firebaseAuth = FirebaseAuth.getInstance();
        databaseOrders = FirebaseDatabase.getInstance().getReference("orders");
        showUser();
        loadOrderCount();

        rowOrderHistory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ProfileActivity.this, OrdersActivity.class));

            }

        });

        rowLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logoutUser();
            }
        });



    }

    private void showUser(){
        String email = firebaseAuth.getCurrentUser().getEmail();
        tvProfileEmail.setText(email);
    }

    private void loadOrderCount(){
        String buyerId = firebaseAuth.getCurrentUser().getUid();
        databaseOrders.orderByChild("buyerId").equalTo(buyerId).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                tvOC.setText(snapshot.getChildrenCount() + "orders");
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(ProfileActivity.this, "Something Went Wrong", Toast.LENGTH_SHORT).show();

            }
        });
    }
    private void logoutUser(){
        firebaseAuth.signOut();
        Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(ProfileActivity.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}