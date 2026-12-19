package com.example.final_project;

import android.content.Context;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class DeskAdapter  extends BaseAdapter  {
    private Context context;
    private ArrayList<Desk> desksList;
    public DeskAdapter(Context c, ArrayList<Desk> dl){
        this.context = c;
        this.desksList = dl;


    }

    @Override
    public int getCount() {
        return desksList.size();
    }

    @Override
    public Object getItem(int position) {
        return desksList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null){
            convertView = LayoutInflater.from(context).inflate(R.layout.item_desk, parent, false);
        }
        Desk d = desksList.get(position);
        ImageView imageView = convertView.findViewById(R.id.iVDesk);
        TextView nameText = convertView.findViewById(R.id.tvDeskName);
        TextView priceText = convertView.findViewById(R.id.tvDeskPrice);
        TextView quantityText = convertView.findViewById(R.id.tvDeskQuantity);
        nameText.setText((d.getName()));
        priceText.setText("$" + d.getPrice());
        quantityText.setText("" + d.getQuantity());
        return  convertView;
    }
}
