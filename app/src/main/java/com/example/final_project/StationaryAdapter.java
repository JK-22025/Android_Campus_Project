package com.example.final_project;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class StationaryAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<Stationary> stationaryList;
    public StationaryAdapter(Context c, ArrayList<Stationary> sl){
        this.context = c;
        this.stationaryList = sl;
    }

    @Override
    public int getCount() {
        return stationaryList.size();
    }

    @Override
    public Object getItem(int i) {
        return stationaryList.get(i);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null){
            convertView = LayoutInflater.from(context).inflate(R.layout.item_stationary, parent, false);

        }
        Stationary s = stationaryList.get(position);
        ImageView imageView = convertView.findViewById(R.id.iVStationery);
        TextView nameText = convertView.findViewById(R.id.tvName);
        TextView priceText = convertView.findViewById(R.id.tvPrice);
        TextView quantityText = convertView.findViewById(R.id.tvQuantity);
        nameText.setText(s.getName());
        priceText.setText("$" + s.getPrice());
        quantityText.setText("" +s.getQuantity());
        return convertView;


    }
}
