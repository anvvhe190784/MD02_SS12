package org.example;

public abstract class Drink implements IPromotion {
    private String id;
    private String name;
    private double price;

    public Drink(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() { return id; }
    public String getName() { return name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public abstract void prepare();

    @Override
    public void applyDiscount(double percentage) {
        this.price = this.price * (1 - percentage / 100);
    }

    public void displayInfo() {
        System.out.print("Mã món: " + id + " | Tên: " + name + " | Giá bán: " + String.format("%,.0f", price) + " VND | Quy trình: ");
        prepare();
    }
}