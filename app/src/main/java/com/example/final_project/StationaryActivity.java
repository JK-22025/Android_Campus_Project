package com.example.final_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class StationaryActivity extends AppCompatActivity {
    GridView gvStationary;
    ArrayList<Product> productList = new ArrayList<>();
    ProductAdapter adapter;
    FirebaseDatabase firebaseDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stationary);
        gvStationary = findViewById(R.id.gvStationary);
        firebaseDatabase = FirebaseDatabase.getInstance();

        adapter = new ProductAdapter(this, productList);
        gvStationary.setAdapter(adapter);

        // Only the Stationery products
        FirebaseDatabase.getInstance().getReference("products")
                .orderByChild("category").equalTo("Stationery")
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        productList.clear();
                        for (DataSnapshot postSnapShot : snapshot.getChildren()) {
                            Product product = postSnapShot.getValue(Product.class);
                            if (product != null) {
                                productList.add(product);
                            }
                        }
                        adapter.notifyDataSetChanged();
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                    }
                });

        // Tap a product: open its details
        gvStationary.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Product p = productList.get(position);
                Intent intent = new Intent(StationaryActivity.this, ActivityProductDetails.class);
                intent.putExtra("name", p.getName());
                intent.putExtra("price", p.getPrice());
                intent.putExtra("quantity", p.getQuantity());
                intent.putExtra("category", p.getCategory());
                intent.putExtra("description", p.getDescription());
                intent.putExtra("image", p.getImage());
                intent.putExtra("color", p.getColor());
                startActivity(intent);
            }
        });
    }
}