package com.example.final_project;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class ProductAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<Product> productList;
    public ProductAdapter(Context c, ArrayList<Product> pl){
        this.context = c;
        this.productList = pl;
    }

    @Override
    public int getCount() {
        return productList.size();
    }

    @Override
    public Object getItem(int position) {
        return productList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null){
            convertView = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);

        }
        Product p = productList.get(position);
        ImageView imageView = convertView.findViewById(R.id.ivProductImage);
        TextView categoryText = convertView.findViewById(R.id.tvProductCategory);
        TextView nameText = convertView.findViewById(R.id.tvProductName);
        TextView priceText = convertView.findViewById(R.id.tvProductPrice);
        imageView.setImageResource(p.getImage());
        imageView.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(p.getColor())));
        categoryText.setText(p.getCategory());
        nameText.setText(p.getName());
        priceText.setText("$" + String.format("%.2f", p.getPrice()));
        return convertView;
    }
}
