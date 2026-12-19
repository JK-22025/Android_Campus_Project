package com.example.final_project;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private String id;
    private String buyerId;
    private List<CartItem> items = new ArrayList<>();
    private int itemCount;
    private double subtotal;
    private double taxes;
    private double total;

    public Order(){

    }

    public Order(String id, String buyerId, List<CartItem> items, int itemCount, double subtotal, double taxes, double total){
        this.id = id;
        this.buyerId = buyerId;
        this.items = items;
        this.itemCount = itemCount;
        this.subtotal = subtotal;
        this.taxes = taxes;
        this.total = total;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBuyerId() {
        return buyerId;
    }

    public void setBuyerId(String buyerId) {
        this.buyerId = buyerId;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public void setItems(List<CartItem> items) {
        this.items = items;
    }

    public int getItemCount() {
        return itemCount;
    }

    public void setItemCount(int itemCount) {
        this.itemCount = itemCount;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getTaxes() {
        return taxes;
    }

    public void setTaxes(double taxes) {
        this.taxes = taxes;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}

