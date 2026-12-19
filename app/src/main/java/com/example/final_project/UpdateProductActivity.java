package com.example.final_project;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class UpdateProductActivity extends AppCompatActivity {
    ListView listViewProduct;
    ArrayList<Product> productsList;
    Update_Product_Adapter adapter;
    DatabaseReference databaseProduct;
    FirebaseAuth firebaseAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update_product);
        listViewProduct = findViewById(R.id.lVProducts);
        databaseProduct = FirebaseDatabase.getInstance().getReference("products");
        firebaseAuth = FirebaseAuth.getInstance();

        productsList = new ArrayList<>();
        adapter = new Update_Product_Adapter(this, productsList);
        listViewProduct.setAdapter(adapter);
        loadProduct();

    }

    private void loadProduct(){
        databaseProduct.orderByChild("sellerId").equalTo(firebaseAuth.getCurrentUser().getUid()).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                productsList.clear();
                for (DataSnapshot postSnapShot : snapshot.getChildren()){
                    Product product = postSnapShot.getValue(Product.class);
                    if (product != null){
                        productsList.add(product);
                    }
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(UpdateProductActivity.this, "Error", Toast.LENGTH_SHORT).show();
            }
        });
    }
}