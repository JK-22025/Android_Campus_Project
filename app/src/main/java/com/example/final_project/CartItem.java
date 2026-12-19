package com.example.final_project;
import com.google.firebase.database.Exclude;

public class CartItem {
    private String name;
    private double price;
    private int amount;
    private int maxQuantity;
    private String category;

    public CartItem(){

    }
    public CartItem(String name, double price, int amount, int maxQuantity, String category){
        this.name = name;
        this.price = price;
        this.amount = amount;
        this.maxQuantity = maxQuantity;
        this.category = category;

    }
    @Exclude
    public double getLineTotal(){
        return price * amount;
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

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public int getMaxQuantity() {
        return maxQuantity;
    }

    public void setMaxQuantity(int maxQuantity) {
        this.maxQuantity = maxQuantity;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
