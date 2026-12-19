package com.example.final_project;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class OrderAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<Order> orderList;

    public OrderAdapter(Context c, ArrayList<Order> ol){
        this.context = c;
        this.orderList = ol;
    }

    @Override
    public int getCount() {
        return orderList.size();
    }

    @Override
    public Object getItem(int i) {
        return orderList.get(i);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null){
            convertView = LayoutInflater.from(context).inflate(R.layout.item_order, parent, false);
        }
        Order o = orderList.get(position);
        TextView numberText = convertView.findViewById(R.id.tvOrderNumber);
        TextView infoText = convertView.findViewById(R.id.tvOrderInfo);
        TextView totalText = convertView.findViewById(R.id.tvOrderTotal);
        String id = o.getId();
        String shortId = id.substring(id.length() - 4).toUpperCase();
        numberText.setText("Order #CM-" + shortId);
        infoText.setText(o.getItemCount() + "items");
        totalText.setText("$" + String.format("%.2f", o.getTotal()));
        return convertView;
    }
}
