package com.example.final_project;

public class Product {
    private String Id;
    private String Sellerid;
    private String name;
    private String description;
    private double price;
    private String category;

    public Product(){

    }
    public Product( String id, String sellerid, String name, String description, double price, String category)
    {
        this.Id = id;
        this.Sellerid = sellerid;
        this.description = description;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public String getSellerid() {
        return Sellerid;
    }

    public void setSellerid(String sellerid) {
        Sellerid = sellerid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
