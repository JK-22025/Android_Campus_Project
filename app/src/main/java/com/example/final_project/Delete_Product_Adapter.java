package com.example.final_project;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;
import java.util.List;

public class Delete_Product_Adapter extends ArrayAdapter<Product> {
    private final Context context;
    private final List<Product> productList;

    public Delete_Product_Adapter(Context c, List<Product> pl){
        super(c, R.layout.item_product_delete, pl);
        this.context = c;
        this.productList = pl;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null){
            convertView = LayoutInflater.from(context).inflate(R.layout.item_product_delete, parent, false);

        }
        Product product = productList.get(position);
        TextView textViewName = convertView.findViewById(R.id.textViewProductName);
        TextView textViewPrice = convertView.findViewById(R.id.textViewProductPrice);
        Button button = convertView.findViewById(R.id.buttonDelete);
        textViewName.setText(product.getName());
        textViewPrice.setText("$" + product.getPrice());
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteProductRecord(product.getId());
            }
        });
        return convertView;
    }

    private void deleteProductRecord(String productID){
        FirebaseDatabase.getInstance().getReference("products").child(productID).removeValue().addOnSuccessListener(aVoid -> Toast.makeText(context, "Product Deleted", Toast.LENGTH_SHORT).show()).addOnFailureListener(aVoid -> Toast.makeText(context, "Delete Failed", Toast.LENGTH_SHORT).show());
    }
}
