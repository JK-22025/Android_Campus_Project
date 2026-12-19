package com.example.final_project;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class CartActivity extends AppCompatActivity {
    TextView tvCartTitle, tvEmptyCart, tvSubtotal, tvTaxes, tvTotal;
    ListView lvCart;
    Button btnCheckout;
    ArrayList<CartItem> cartList;
    CartAdapter adapter;
    DatabaseReference databaseOrders;
    FirebaseAuth firebaseAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cart);
        tvCartTitle = findViewById(R.id.tvCartTitle);
        tvEmptyCart = findViewById(R.id.tvEmptyCart);
        tvSubtotal = findViewById(R.id.tvSubtotal);
        tvTaxes = findViewById(R.id.tvTaxes);
        tvTotal = findViewById(R.id.tvTotal);
        lvCart = findViewById(R.id.lvCart);
        btnCheckout = findViewById(R.id.btnCheckout);

        databaseOrders = FirebaseDatabase.getInstance().getReference("orders");
        firebaseAuth = FirebaseAuth.getInstance();
        cartList = CartManagment.getItems();
        adapter = new CartAdapter(this, cartList);
        lvCart.setAdapter(adapter);
        updateTotals();


        btnCheckout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                placeOrder();
            }
        });







    }

    public void updateTotals(){
        int count = CartManagment.getItemCount();
        double subtotal = CartManagment.getSubtotal();
        double taxes = CartManagment.getTaxes();
        double total = CartManagment.getTotal();

        tvCartTitle.setText("My Cart (" + count + "items)");
        tvSubtotal.setText("$" + String.format("%.2f",  subtotal));
        tvTaxes.setText("$" + String.format("%.2f", taxes));
        tvTotal.setText("$" + String.format("%.2f", total));
        btnCheckout.setText("Checkout · $" + String.format("%.2f", total));

        if (cartList.isEmpty()){
            tvEmptyCart.setVisibility(View.VISIBLE);
            btnCheckout.setEnabled(false);
        }else{
            tvEmptyCart.setVisibility(View.GONE);
            btnCheckout.setEnabled(true);

        }
    }

    private void placeOrder(){
        if (firebaseAuth.getCurrentUser() == null){
            Toast.makeText(this, "Please log in first", Toast.LENGTH_SHORT).show();
            return;
        }
        if (cartList.isEmpty()){
            Toast.makeText(this, "Your cart is empty", Toast.LENGTH_SHORT).show();
            return;
        }
        String buyerId = firebaseAuth.getCurrentUser().getUid();
        String id = databaseOrders.push().getKey();
        if (TextUtils.isEmpty(id))
            return;
        Order order = new Order(id, buyerId, new ArrayList<>(cartList), CartManagment.getItemCount(), CartManagment.getSubtotal(), CartManagment.getTaxes(), CartManagment.getTotal());
        databaseOrders.child(id).setValue(order).addOnSuccessListener(aVoid -> {
            Toast.makeText(this, "Order placed", Toast.LENGTH_SHORT).show();
            CartManagment.clear();
            startActivity(new Intent(CartActivity.this, OrdersActivity.class));
            finish();
        }).addOnFailureListener(e -> {
            Toast.makeText(this, "Order failed", Toast.LENGTH_SHORT).show();
        });
    }
}