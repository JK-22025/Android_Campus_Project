package com.example.final_project;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Activity_edit_product extends AppCompatActivity {
    EditText EtName, EtDescription, EtPrice, EtQuantity, EtCategory;
    Button btnUpdate;
    DatabaseReference databaseProduct;
    String productId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_product);
        databaseProduct = FirebaseDatabase.getInstance().getReference("products");
        EtName = findViewById(R.id.EdProduct_Name);
        EtDescription = findViewById(R.id.EdProduct_Description);
        EtPrice = findViewById(R.id.EdProduct_Price);
        EtQuantity = findViewById(R.id.EdProduct_Quantity);
        EtCategory = findViewById(R.id.EdProduct_Category);
        btnUpdate = findViewById(R.id.btnUpdate);

        // Fill the form with the product's current info
        Intent intent = getIntent();
        productId = intent.getStringExtra("id");
        EtName.setText(intent.getStringExtra("name"));
        EtPrice.setText(String.valueOf(intent.getDoubleExtra("price", 0)));
        EtQuantity.setText(String.valueOf(intent.getIntExtra("quantity", 0)));
        EtCategory.setText(intent.getStringExtra("category"));
        EtDescription.setText(intent.getStringExtra("description"));

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateProduct();
            }
        });

    }

    private void updateProduct(){
        String name = EtName.getText().toString().trim();
        String description = EtDescription.getText().toString().trim();
        String strPrice = EtPrice.getText().toString().trim();
        String strQuantity = EtQuantity.getText().toString().trim();
        String category = EtCategory.getText().toString().trim();

        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(description) || TextUtils.isEmpty(strPrice) || TextUtils.isEmpty(strQuantity) || TextUtils.isEmpty(category)){
            Toast.makeText(this, "Fill All the fields", Toast.LENGTH_SHORT).show();
            return;
        }
        double price = Double.parseDouble(strPrice);
        int quantity = Integer.parseInt(strQuantity);

        int image;
        String color;
        if (category.equalsIgnoreCase("Stationery")) {
            category = "Stationery";
            image = R.drawable.outline_ink_pen_24;
            color = "#DFEFFC";
        } else if (category.equalsIgnoreCase("Bags")) {
            category = "Bags";
            image = R.drawable.outline_checked_bag_24;
            color = "#FCE7DC";
        } else if (category.equalsIgnoreCase("Desk")) {
            category = "Desk";
            image = R.drawable.ic_lightbulb;
            color = "#DFF3EC";
        } else if (category.equalsIgnoreCase("Study")) {
            category = "Study";
            image = R.drawable.outline_book_24;
            color = "#ECE6FB";
        } else {
            EtCategory.setError("Category must be Stationery, Bags, Desk or Study");
            EtCategory.requestFocus();
            return;
        }

        Product product = new Product(name, price, quantity, category, description, image, color);
        product.setId(productId);
        product.setSellerId(FirebaseAuth.getInstance().getCurrentUser().getUid());

        // Same id = replaces the old product
        databaseProduct.child(productId).setValue(product).addOnSuccessListener(aVoid -> {
            Toast.makeText(this, "Product updated", Toast.LENGTH_SHORT).show();
            finish();
        }).addOnFailureListener(e -> {
            Toast.makeText(this, "Isn't Successful", Toast.LENGTH_SHORT).show();
        });

    }
}