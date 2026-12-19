package com.example.final_project;

import java.util.ArrayList;

public class CartManagment {
    private static final ArrayList<CartItem> items = new ArrayList<>();
    public static final double Tax_Rate = 0.14975;

    public static ArrayList<CartItem> getItems(){
        return items;
    }

    public static void addItem(CartItem newItem){
        for(CartItem item : items){
            if (item.getName().equals(newItem.getName())){
                int newAmount = item.getAmount() + newItem.getAmount();
                item.setAmount(Math.min(newAmount, item.getMaxQuantity()));
                return;
            }
        }
        items.add(newItem);
    }

    public static int getItemCount(){
        int count = 0;
        for (CartItem item : items){
            count += item.getAmount();
        }
        return count;
    }

    public static double getSubtotal(){
        double subtotal = 0;
        for (CartItem item : items){
            subtotal += item.getLineTotal();

        }

        return subtotal;
    }

    public static double getTaxes(){
        return getSubtotal() * Tax_Rate;
    }
    public static double getTotal(){
        return getSubtotal() + getTaxes();
    }

    public static void clear(){
        items.clear();
    }


}
