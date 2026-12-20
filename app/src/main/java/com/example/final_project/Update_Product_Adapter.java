package com.example.final_project;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class Update_Product_Adapter extends ArrayAdapter<Product> {
    private final Context context;
    private final List<Product> productList;

    public Update_Product_Adapter(Context c, List<Product> pl){
        super(c, R.layout.item_update_product, pl);
        this.context = c;
        this.productList = pl;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null){
            convertView = LayoutInflater.from(context).inflate(R.layout.item_update_product, parent, false);
        }
        Product product = productList.get(position);
        TextView textViewName = convertView.findViewById(R.id.textViewProductName);
        TextView textViewPrice = convertView.findViewById(R.id.textViewProductPrice);
        Button button = convertView.findViewById(R.id.buttonUpdate);
        textViewName.setText(product.getName());
        textViewPrice.setText("$" + product.getPrice());

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, Activity_edit_product.class);
                intent.putExtra("id", product.getId());
                intent.putExtra("name", product.getName());
                intent.putExtra("price", product.getPrice());
                intent.putExtra("quantity", product.getQuantity());
                intent.putExtra("category", product.getCategory());
                intent.putExtra("description", product.getDescription());
                context.startActivity(intent);
            }
        });
        return convertView;
    }
}