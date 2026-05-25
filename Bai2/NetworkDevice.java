package org.example;

public class NetworkDevice extends Asset {
    private int numberOfPorts;

    public NetworkDevice(String assetCode, String name, double purchasePrice, int numberOfPorts) {
        super(assetCode, name, purchasePrice);
        this.numberOfPorts = numberOfPorts;
    }

    @Override
    public double getMarketValue(int years) {
        return purchasePrice * Math.pow((1 - 0.10), years);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println(" | Số cổng mạng: " + numberOfPorts + " ports [Thiết bị mạng]");
    }
}
