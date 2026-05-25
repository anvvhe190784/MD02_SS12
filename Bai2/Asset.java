package org.example;

public abstract class Asset {
    protected String assetCode;
    protected String name;
    protected double purchasePrice;

    public Asset(String assetCode, String name, double purchasePrice) {
        this.assetCode = assetCode;
        this.name = name;
        this.purchasePrice = purchasePrice;
    }

    public String getAssetCode() { return assetCode; }
    public String getName() { return name; }
    public double getPurchasePrice() { return purchasePrice; }
    public void setPurchasePrice(double purchasePrice) { this.purchasePrice = purchasePrice; }

    public abstract double getMarketValue(int years);

    public void displayInfo() {
        System.out.print("Mã: " + assetCode + " | Tên: " + name + " | Giá gốc: " + String.format("%,.0f", purchasePrice) + " VND");
    }
}
