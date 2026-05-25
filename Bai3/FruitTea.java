package org.example;

public class FruitTea extends Drink {
    public FruitTea(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void prepare() {
        System.out.println("Ủ cốt trà ô long -> Lắc đều với đá viên và trái cây tươi nhiệt đới.");
    }
}
