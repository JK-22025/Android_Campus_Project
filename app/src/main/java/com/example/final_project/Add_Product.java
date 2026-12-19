package com.example.final_project;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Add_Product extends AppCompatActivity {
EditText EtName, EtDescription, EtPrice, EtQuantity, EtCategory;
Button btnSave;
DatabaseReference databaseProduct;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_product);
        databaseProduct = FirebaseDatabase.getInstance().getReference("products");
        EtName = findViewById(R.id.EdProduct_Name);
        EtDescription = findViewById(R.id.EdProduct_Description);
        EtPrice = findViewById(R.id.EdProduct_Price);
        EtQuantity = findViewById(R.id.EdProduct_Quantity);
        EtCategory = findViewById(R.id.EdProduct_Category);
        btnSave = findViewById(R.id.btnSave);
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveProduct();
            }
        });


    }

    private void saveProduct(){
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
        String id = databaseProduct.push().getKey();
        if (id == null) return;
        Product product = new Product(name, price, quantity, category, description, image, color);
        product.setId(id);
        product.setSellerId(FirebaseAuth.getInstance().getCurrentUser().getUid());
        databaseProduct.child(id).setValue(product).addOnSuccessListener(aVoid -> {
            Toast.makeText(this, "Product added", Toast.LENGTH_SHORT).show();
            finish();
        }).addOnFailureListener(e -> {
            Toast.makeText(this, "Isn't Sucessful", Toast.LENGTH_SHORT).show();
        });



    }
}