package com.example.final_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class BrowseActivity extends AppCompatActivity {
    TextView tvPC;
    GridView gvProducts;
    ArrayList<Product> productList = new ArrayList<>();
    ProductAdapter adapter;
    DatabaseReference databaseProduct;
    String search;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_browse);
        tvPC = findViewById(R.id.tvProductCount);
        gvProducts = findViewById(R.id.gvProducts);
        databaseProduct = FirebaseDatabase.getInstance().getReference("products");
        search = getIntent().getStringExtra("search");

        adapter = new ProductAdapter(this, productList);
        gvProducts.setAdapter(adapter);

        // Read every seller's products from Firebase
        databaseProduct.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                productList.clear();
                for (DataSnapshot postSnapShot : snapshot.getChildren()) {
                    Product product = postSnapShot.getValue(Product.class);
                    if (product == null) continue;

                    // If something was searched, skip products whose name doesn't contain it
                    if (search != null && !search.isEmpty()
                            && !product.getName().toLowerCase().contains(search.toLowerCase())) {
                        continue;
                    }
                    productList.add(product);
                }

                if (search != null && !search.isEmpty()) {
                    tvPC.setText(productList.size() + " results for \"" + search + "\"");
                } else {
                    tvPC.setText(productList.size() + " products");
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(BrowseActivity.this, "Couldn't load products", Toast.LENGTH_SHORT).show();
            }
        });

        gvProducts.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Product p = productList.get(position);
                Intent intent = new Intent(BrowseActivity.this, ActivityProductDetails.class);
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