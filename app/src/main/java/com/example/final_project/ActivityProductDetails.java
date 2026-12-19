package com.example.final_project;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class ActivityProductDetails extends AppCompatActivity {
    ImageButton btnBack, btnFavourite;

    // Picture
    FrameLayout flImage;
    ImageView ivProduct;

    // Product info
    TextView tvCategory, tvStock, tvName, tvPrice, tvAvailable, tvDescription;

    // Seller card
    TextView tvSellerInitials, tvSellerName, tvSellerSchool;

    // Bottom bar
    TextView btnMinus, tvAmount, btnPlus;
    Button btnAddToCart;


    private int amount = 1;
    private boolean isFavourite = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_product_details);
        btnBack = findViewById(R.id.btnBack);
        btnFavourite = findViewById(R.id.btnFavourite);
        flImage = findViewById(R.id.flImage);
        ivProduct = findViewById(R.id.ivProduct);
        tvCategory = findViewById(R.id.tvCategory);
        tvStock = findViewById(R.id.tvStock);
        tvName = findViewById(R.id.tvName);
        tvPrice = findViewById(R.id.tvPrice);
        tvAvailable = findViewById(R.id.tvAvailable);
        tvDescription = findViewById(R.id.tvDescription);

        tvSellerInitials = findViewById(R.id.tvSellerInitials);
        tvSellerName = findViewById(R.id.tvSellerName);
        tvSellerSchool = findViewById(R.id.tvSellerSchool);

        btnMinus = findViewById(R.id.btnMinus);
        tvAmount = findViewById(R.id.tvAmount);
        btnPlus = findViewById(R.id.btnPlus);
        btnAddToCart = findViewById(R.id.btnAddToCart);
        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
        double price = intent.getDoubleExtra("price", 0);
        int quantity = intent.getIntExtra("quantity", 0);
        String category = intent.getStringExtra("category");
        String description = intent.getStringExtra("description");
        int image = intent.getIntExtra("image", R.drawable.ic_lightbulb);
        tvName.setText(name);
        tvCategory.setText(category);
        tvPrice.setText("$" + String.format("%.2f", price));
        tvAvailable.setText("CAD ." + quantity + "Available");
        tvDescription.setText(description);
        ivProduct.setImageResource(image);

        if (quantity == 0){
            tvStock.setText("Out of stock");
            amount = 0;
            btnAddToCart.setEnabled(false);
        }
        tvAmount.setText(String.valueOf(amount));

        btnFavourite.setOnClickListener(v -> {
            isFavourite = !isFavourite;
            btnFavourite.setImageResource(isFavourite ? R.drawable.ic_star : R.drawable.ic_star_border);
            Toast.makeText(this, isFavourite ? "Added to favourites" : "Removed from favourites", Toast.LENGTH_SHORT).show();
        });

        btnMinus.setOnClickListener(v -> {
            if(amount > 1){
                amount--;
                tvAmount.setText(String.valueOf(amount));
            }
        });
        btnPlus.setOnClickListener(v -> {
            if (amount < quantity){
                amount++;
                tvAmount.setText(String.valueOf(amount));
            }else{
                Toast.makeText(this, "Only" + quantity + "available", Toast.LENGTH_SHORT).show();
            }
        });
        btnAddToCart.setOnClickListener(v -> {
            CartManagment.addItem(new CartItem(name, price, amount, quantity, category));
            Toast.makeText(this, "Added " + amount + " × " + name + " to cart", Toast.LENGTH_SHORT).show();
        });

        btnBack.setOnClickListener(v -> finish());




    }
}