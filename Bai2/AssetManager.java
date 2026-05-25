package org.example;

public class AssetManager {
    private Asset[] list = new Asset[100];
    private int count = 0;

    public void addAsset(Asset asset) {
        if (count < list.length) {
            list[count++] = asset;
            System.out.println("Thêm tài sản thành công!");
        } else {
            System.out.println("Bộ nhớ hệ thống đã đầy!");
        }
    }

    public void generateReport(int years) {
        if (count == 0) {
            System.out.println("Không có tài sản nào trong hệ thống.");
            return;
        }
        System.out.println("\n--- BÁO CÁO GIÁ TRỊ TÀI SẢN (SAU " + years + " NĂM KHẤU HAO) ---");
        for (int i = 0; i < count; i++) {
            list[i].displayInfo();
            showValue(list[i], years);
        }
    }

    public void showValue(Asset a, int years) {
        double currentMarketValue = a.getMarketValue(years);
        System.out.println("   -> Giá trị hiện tại: " + String.format("%,.0f", currentMarketValue) + " VND");
    }

    public Asset search(String assetCode) {
        for (int i = 0; i < count; i++) {
            if (list[i].getAssetCode().equalsIgnoreCase(assetCode)) {
                return list[i];
            }
        }
        return null;
    }

    public void search(double minPrice) {
        boolean found = false;
        System.out.println("\n--- TÀI SẢN CÓ GIÁ MUA TRÊN " + String.format("%,.0f", minPrice) + " VND ---");
        for (int i = 0; i < count; i++) {
            if (list[i].getPurchasePrice() > minPrice) {
                list[i].displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy tài sản nào thỏa mãn điều kiện giá.");
        }
    }
}