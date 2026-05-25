package org.example;

public abstract class Staff {
    protected String id;
    protected String name;
    protected double baseSalary;

    public Staff(String id, String name, double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getId() { return id; }
    public void setName(String name) { this.name = name; }
    public void setBaseSalary(double baseSalary) { this.baseSalary = baseSalary; }

    public abstract double calculateTotalSalary();

    public void displayInfo() {
        System.out.print("ID: " + id + " | Tên: " + name + " | Lương cơ bản: " + String.format("%,.0f", baseSalary) + " VND");
    }
}