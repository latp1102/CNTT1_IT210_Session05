package org.example.session05.b2.restaurant;

public class Dish {
    private Long id;
    private String name;
    private double price;
    private boolean isAvailable;

    public Dish() {
    }

    public Dish(Long id, String name, double price, boolean isAvailable) {
        this.id = id;
        this.isAvailable = isAvailable;
        this.name = name;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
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
}
