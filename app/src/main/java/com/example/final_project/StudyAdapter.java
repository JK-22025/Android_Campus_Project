package com.example.final_project;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class StudyAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<Study> studiesList;

    public StudyAdapter(Context c, ArrayList<Study> sl){
        this.context = c;
        this.studiesList = sl;
    }

    @Override
    public int getCount() {
        return studiesList.size();
    }

    @Override
    public Object getItem(int position) {
        return studiesList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null){
            convertView = LayoutInflater.from(context).inflate(R.layout.item_study, parent, false);

        }
        Study s = studiesList.get(position);
        TextView nameText = convertView.findViewById(R.id.tvStudyName);
        TextView priceText = convertView.findViewById(R.id.tvStudyPrice);
        TextView quantityText = convertView.findViewById(R.id.tvStudyQuantity);
        nameText.setText(s.getName());
        priceText.setText("$" + s.getPrice());
        quantityText.setText( s.getQuantity() + "available");
        return convertView;
    }
}
