package org.example;

public class Computer extends Asset {
    private int ram;
    private String cpu;

    public Computer(String assetCode, String name, double purchasePrice, int ram, String cpu) {
        super(assetCode, name, purchasePrice);
        this.ram = ram;
        this.cpu = cpu;
    }

    @Override
    public double getMarketValue(int years) {
        return purchasePrice * Math.pow((1 - 0.20), years);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println(" | Cấu hình: CPU " + cpu + ", RAM " + ram + "GB [Máy tính]");
    }
}