package com.example.final_project;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class BagsAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<Bags> bagsList;

    public BagsAdapter(Context c, ArrayList<Bags> bl){
        this.context = c;
        this.bagsList = bl;

    }

    @Override
    public int getCount() {
        return bagsList.size();
    }

    @Override
    public Object getItem(int position) {
        return bagsList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null){
            convertView = LayoutInflater.from(context).inflate(R.layout.item_bags, parent, false);
        }

            Bags b = bagsList.get(position);
            TextView textName = convertView.findViewById(R.id.tvBagName);
            TextView textPrice = convertView.findViewById(R.id.tvBagPrice);
            TextView textQuantity = convertView.findViewById(R.id.tvBagQuantity);
            textName.setText(b.getName());
            textPrice.setText("$" + b.getPrice());
            textQuantity.setText("" + b.getQuantity());

        return convertView;
    }
}
