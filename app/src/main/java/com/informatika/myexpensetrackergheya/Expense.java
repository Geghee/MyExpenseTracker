package com.informatika.myexpensetrackergheya;

import java.util.UUID;

public class Expense {
    private String id;
    private String name;
    private long amount;
    private String category;
    private String date; //dengan format "dd/MM/yyy"

    public Expense(String name, double amount, String category, String date){
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.amount = (long) amount;
        this.category = category;
        this.date = date;
    }

    // Constructor untuk edit (dengan ID)
    public Expense(String id, String name, double amount, String category, String date) {
        this.id = id;
        this.name = name;
        this.amount = (long) amount;
        this.category = category;
        this.date = date;
    }

    // Getters dan Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public long getAmount() { return amount; }
    public void setAmount(long amount) { this.amount = (long) amount; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}
