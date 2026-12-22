package com.example.final_project;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.google.firebase.Firebase;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Buyer extends AppCompatActivity {

    TextView tvGreeting;
    EditText etSearch;
    ImageButton IBStation, IBbags, IbDesk, IbStudy;

    // Featured products
    ImageButton btnBook, btnLamp, btnLaptop, btnProduct4;
    FirebaseAuth firebaseAuth;
    FirebaseDatabase firebaseDatabase;

    // Bottom menu
    BottomNavigationView bottomNav;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_buyer);
        tvGreeting = findViewById(R.id.tvGreeting);
        etSearch = findViewById(R.id.etSearch);

        IBStation = findViewById(R.id.IBStation);
        IBbags = findViewById(R.id.IBbags);
        IbDesk = findViewById(R.id.IbDesk);
        IbStudy = findViewById(R.id.IbStudy);

        btnBook = findViewById(R.id.btnBook);
        btnLamp = findViewById(R.id.btnLamp);
        btnLaptop = findViewById(R.id.btnLaptop);
        btnProduct4 = findViewById(R.id.btnProduct4);
        firebaseAuth = FirebaseAuth.getInstance();
        firebaseDatabase = FirebaseDatabase.getInstance();

        bottomNav = findViewById(R.id.bottomNav);

        etSearch.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                doSearch();
                return true;
            }
            return false;
        });

        // Category tiles
        IBStation.setOnClickListener(v ->
                startActivity(new Intent(Buyer.this, StationaryActivity.class)));
        IBbags.setOnClickListener(v ->
                startActivity(new Intent(Buyer.this, ActivityBags.class)));
        IbDesk.setOnClickListener(v ->
                startActivity(new Intent(Buyer.this, ActivityDesk.class)));
        IbStudy.setOnClickListener(v ->
                startActivity(new Intent(Buyer.this, ActivityStudy.class)));

        // Featured products
        btnBook.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDetails("Spiral Notebook 3-Pack", 8.99, 12, "Stationery",
                        "Three 100-page ruled notebooks with sturdy covers. Great for keeping each class separate.",
                        R.drawable.outline_book_24, "#DFEFFC");
            }
        });
        btnLamp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDetails("LED Desk Lamp", 24.50, 12, "Desk accessories",
                        "Adjustable LED lamp with 3 brightness levels and a USB charging port. Barely used, perfect for late-night study sessions.",
                        R.drawable.ic_lightbulb, "#DFF3EC");
            }
        });
        btnLaptop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDetails("Laptop Backpack", 39.00, 5, "Bags",
                        "Padded laptop sleeve fits up to 15\", with lots of pockets for chargers and notebooks.",
                        R.drawable.outline_checked_bag_24, "#FCE7DC");
            }
        });
        btnProduct4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDetails("Gel Pen Set (12)", 6.75, 20, "Stationery",
                        "12 smooth gel pens in assorted colours. Good for notes and colour-coding.",
                        R.drawable.outline_ink_pen_24, "#ECE6FB");
            }
        });

        // Bottom menu
        bottomNav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                int id = menuItem.getItemId();
                if (id == R.id.nav_browse) {
                    startActivity(new Intent(Buyer.this, BrowseActivity.class));
                } else if (id == R.id.nav_cart) {
                    startActivity(new Intent(Buyer.this, CartActivity.class));
                } else if (id == R.id.nav_orders) {
                    startActivity(new Intent(Buyer.this, OrdersActivity.class));
                } else if (id == R.id.nav_profile) {
                    startActivity(new Intent(Buyer.this, ProfileActivity.class));
                }
                return false;
            }
        });

        // Show the logged-in user's first name
        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        FirebaseDatabase.getInstance().getReference("users").child(uid)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        User user = snapshot.getValue(User.class);
                        if (user != null && user.getName() != null && !user.getName().isEmpty()) {
                            String firstName = user.getName().split(" ")[0];
                            tvGreeting.setText("Hi, " + firstName);
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                    }
                });



    }

    private void doSearch(){
        String search = etSearch.getText().toString().trim();
        Intent intent = new Intent(Buyer.this, BrowseActivity.class);
        intent.putExtra("search", search);
        startActivity(intent);
    }

    private void openDetails(String name, double price, int quantity, String category,
                             String description, int image, String color) {
        Intent intent = new Intent(Buyer.this, ActivityProductDetails.class);
        intent.putExtra("name", name);
        intent.putExtra("price", price);
        intent.putExtra("quantity", quantity);
        intent.putExtra("category", category);
        intent.putExtra("description", description);
        intent.putExtra("image", image);
        intent.putExtra("color", color);
        startActivity(intent);
    }

}