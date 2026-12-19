package com.example.final_project;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class CartAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<CartItem> cartList;

    public CartAdapter(Context c, ArrayList<CartItem> cl){
        this.context = c;
        this.cartList = cl;

    }

    @Override
    public int getCount() {
        return cartList.size();
    }

    @Override
    public Object getItem(int position) {
        return cartList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null){
            convertView = LayoutInflater.from(context).inflate(R.layout.item_cart, parent, false);
        }

            CartItem c = cartList.get(position);
            TextView nameText = convertView.findViewById(R.id.tvCartName);
            TextView priceText = convertView.findViewById(R.id.tvCartPrice);
            TextView amountText = convertView.findViewById(R.id.tvCartAmount);
            TextView btnMinus = convertView.findViewById(R.id.btnCartMinus);
            TextView btnPlus = convertView.findViewById(R.id.btnCartPlus);
            TextView btnRemove = convertView.findViewById(R.id.btnRemove);
            nameText.setText(c.getName());
            priceText.setText("$" + String.format("%.2f", c.getLineTotal()));
            amountText.setText(String.valueOf(c.getAmount()));

            btnMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (c.getAmount() > 1){
                        c.setAmount(c.getAmount() - 1);
                        refresh();
                    }
                }
            });

            btnPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (c.getAmount() < c.getMaxQuantity()){
                        c.setAmount(c.getAmount() + 1);
                        refresh();
                    }
                }
            });

            btnRemove.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    cartList.remove(position);
                    refresh();
                }
            });



        return convertView;
    }
    private void refresh(){
        notifyDataSetChanged();
        ((CartActivity) context).updateTotals();
        
    }
}
