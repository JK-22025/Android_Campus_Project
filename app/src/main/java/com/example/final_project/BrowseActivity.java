package com.example.final_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class BrowseActivity extends AppCompatActivity {
TextView tvPC;
GridView gvProducts;
ArrayList<Product> productList = new ArrayList<>();
ProductAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_browse);
        tvPC = findViewById(R.id.tvProductCount);
        gvProducts = findViewById(R.id.gvProducts);

        productList.add(new Product("Spriral Notebook 3-Pack", 8.99, 12, "Stationary", "Three 100-page ruled notebooks with sturdy covers. Great for keeping each class separate.", R.drawable.outline_book_24, "#DFEFFC"));
        productList.add(new Product("Laptop Backpack", 39.00, 5, "Bags", "Padded laptoips sleeve fits ip to 15\", with lots of pockets for chargers and notebooks", R.drawable.outline_checked_bag_24, "#FCE7DC"));
        productList.add(new Product("LED Desk Lamp", 24.50, 12, "Desk accessories",
                "Adjustable LED lamp with 3 brightness levels and a USB charging port. Barely used, perfect for late-night study sessions.",
                R.drawable.ic_lightbulb, "#DFF3EC"));
        productList.add(new Product("Gel Pen Set (12)", 6.75, 20, "Stationery",
                "12 smooth gel pens in assorted colours. Good for notes and colour-coding.",
                R.drawable.outline_ink_pen_24, "#ECE6FB"));
        productList.add(new Product("Study Planner 2027", 12.00, 10, "Study supplies",
                "Weekly and monthly planner with space for deadlines, exams and class schedules.",
                R.drawable.outline_book_24, "#FCE7DC"));

        tvPC.setText(productList.size() + "products");
        adapter = new ProductAdapter(this, productList);
        gvProducts.setAdapter(adapter);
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