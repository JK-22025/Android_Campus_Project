package com.example.final_project;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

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
        return null;
    }
}
