package com.example.final_project;

import android.content.Context;
import android.widget.BaseAdapter;

import java.util.ArrayList;

public class Bags {
    private String name;
    private double price;
    private int quantity;

    public Bags() {
    }

    public Bags(String name, double price, int quantity){
        this.name = name;
        this.price = price;
        this.quantity = quantity;

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

}
