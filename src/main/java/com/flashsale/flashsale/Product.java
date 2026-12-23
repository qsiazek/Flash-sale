package com.flashsale.flashsale;

public class Product {
    private int id;
    private String category;
    private String manufacturer;
    private String model;
    private int availability;
    private double price;


    public Product(int id, String category, String manufacturer, String model, int availability, double price){
        this.id=id;
        this.category=category;
        this.manufacturer=manufacturer;
        this.model=model;
        this.availability=availability;
        this.price=price;
    }
    public int getId(){
        return id;

    }

    public String getCategory(){
        return category;
    }

    public String getManufacturer(){
        return  manufacturer;
    }

    public String getModel(){
        return model;
    }
    public int getAvailability(){
        return availability;
    }

    public double getPrice() {
        return price;
    }

    public void decreaseAvailibility(int quantity){
        availability=availability-quantity;
    }
}
