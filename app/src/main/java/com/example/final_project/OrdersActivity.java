package com.example.final_project;

import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;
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
import java.util.Collections;

public class OrdersActivity extends AppCompatActivity {
    ListView lvOrders;
    TextView tvNoOrders;

    ArrayList<Order> orderList = new ArrayList<>();
    OrderAdapter adapter;
    DatabaseReference databaseOrders;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_orders);
        lvOrders = findViewById(R.id.lvOrders);
        tvNoOrders = findViewById(R.id.tvNoOrders);
        adapter = new OrderAdapter(this, orderList);
        lvOrders.setAdapter(adapter);

        databaseOrders = FirebaseDatabase.getInstance().getReference("orders");

        String buyerId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        databaseOrders.orderByChild("buyerId").equalTo(buyerId).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                orderList.clear();
                for (DataSnapshot snap : snapshot.getChildren()){
                    Order order = snap.getValue(Order.class);
                    orderList.add(order);
                }

                Collections.reverse(orderList);
                adapter.notifyDataSetChanged();
                if (orderList.isEmpty()){
                    tvNoOrders.setVisibility(View.VISIBLE);
                }else{
                    tvNoOrders.setVisibility(View.GONE);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(OrdersActivity.this, "Couldn't load the orders", Toast.LENGTH_SHORT).show();
            }
        });

    }
}