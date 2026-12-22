package com.example.final_project;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;

public class CRUDSeller extends AppCompatActivity {
Button btnAdd, btnView, btnUpdate, btnDelete, btnLogout;
FirebaseAuth firebaseAuth;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_crudseller);
        btnAdd = findViewById(R.id.btnAddProduct);
        btnView = findViewById(R.id.btnViewProduct);
        btnUpdate = findViewById(R.id.btnUpdateProduct);
        btnDelete = findViewById(R.id.btnDeleteProduct);
        btnLogout = findViewById(R.id.Logout);
        firebaseAuth = FirebaseAuth.getInstance();
        btnAdd.setOnClickListener(v -> startActivity(new Intent(CRUDSeller.this, Add_Product.class)));
        btnView.setOnClickListener(v -> startActivity(new Intent(CRUDSeller.this, ViewProduct.class)));
        btnUpdate.setOnClickListener(v -> startActivity(new Intent(CRUDSeller.this, UpdateProductActivity.class)));
        btnDelete.setOnClickListener(v -> startActivity(new Intent(CRUDSeller.this, Delete_Product.class)));
        btnLogout.setOnClickListener(v -> {
            firebaseAuth.signOut();
            Intent intent = new Intent(CRUDSeller.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

    }
}