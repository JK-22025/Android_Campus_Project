package com.example.final_project;

import android.os.Bundle;
import android.widget.ListView;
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

import java.util.ArrayList;

public class ViewProduct extends AppCompatActivity {
    ListView listViewProduct;
    DatabaseReference databaseProduct;
    ArrayList<Product> productsList;
    FirebaseAuth firebaseAuth;
    ProductAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_product);
        listViewProduct = findViewById(R.id.lVProducts);
        firebaseAuth = FirebaseAuth.getInstance();

        databaseProduct = FirebaseDatabase.getInstance().getReference("products");

        productsList = new ArrayList<>();
        adapter = new ProductAdapter(this,productsList);

        listViewProduct.setAdapter(adapter);

        databaseProduct.orderByChild("sellerId").equalTo(FirebaseAuth.getInstance().getCurrentUser().getUid()).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                productsList.clear();
                for (DataSnapshot postSnapShot : snapshot.getChildren()){
                    Product product = postSnapShot.getValue(Product.class);
                    if (product !=null){
                        productsList.add(product);
                    }
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(ViewProduct.this, "something wrong", Toast.LENGTH_SHORT).show();

            }
        });

    }
}