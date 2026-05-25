package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Drink> menu = new ArrayList<>();

        menu.add(new Coffee("CF01", "Bạc xỉu đá máy", 35000));
        menu.add(new FruitTea("TR01", "Trà măng cụt mãng cầu", 45000));

        while (true) {
            System.out.println("\n===== HỆ THỐNG QUẢN LÝ ĐỒ UỐNG COFFEESHOP PRO =====");
            System.out.println("1. Thêm món mới vào Menu");
            System.out.println("2. Hiển thị danh mục Menu");
            System.out.println("3. Áp dụng chương trình giảm giá (%)");
            System.out.println("4. Xóa món khỏi Menu theo Mã");
            System.out.println("5. Thống kê giá tiền trung bình");
            System.out.println("6. Thoát");
            System.out.print("Chọn chức năng (1-6): ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Chọn phân loại (1 - Cà phê, 2 - Trà trái cây): ");
                    int type = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhập mã đồ uống: ");
                    String id = sc.nextLine();
                    System.out.print("Nhập tên món ăn/thức uống: ");
                    String name = sc.nextLine();
                    System.out.print("Nhập giá niêm yết: ");
                    double price = Double.parseDouble(sc.nextLine());

                    if (type == 1) {
                        menu.add(new Coffee(id, name, price));
                        System.out.println("Đã thêm Cà phê mới vào hệ thống!");
                    } else if (type == 2) {
                        menu.add(new FruitTea(id, name, price));
                        System.out.println("Đã thêm Trà trái cây mới vào hệ thống!");
                    } else {
                        System.out.println("Phân loại món không hợp lệ!");
                    }
                    break;

                case 2:
                    if (menu.isEmpty()) {
                        System.out.println("Menu hiện tại chưa có món nào!");
                        break;
                    }
                    System.out.println("\n--- MENU COFFEESHOP PRO ---");
                    for (Drink d : menu) {
                        d.displayInfo();
                    }
                    break;

                case 3:
                    if (menu.isEmpty()) {
                        System.out.println("Menu trống, không thể áp dụng giảm giá!");
                        break;
                    }
                    System.out.print("Nhập phần trăm giảm giá muốn áp dụng (ví dụ 10 cho 10%): ");
                    double percent = Double.parseDouble(sc.nextLine());

                    for (Drink d : menu) {
                        d.applyDiscount(percent);
                    }
                    System.out.println("Đã cập nhật lại giá toàn bộ Menu sau khi giảm " + percent + "%!");
                    break;

                case 4:
                    System.out.print("Nhập mã đồ uống cần xóa khỏi danh mục: ");
                    String deleteId = sc.nextLine();
                    boolean removed = false;

                    for (int i = 0; i < menu.size(); i++) {
                        if (menu.get(i).getId().equalsIgnoreCase(deleteId)) {
                            menu.remove(i);
                            removed = true;
                            System.out.println("Đã xóa món thành công khỏi Menu.");
                            break;
                        }
                    }
                    if (!removed) {
                        System.out.println("Không tìm thấy món ăn nào ứng với mã vừa nhập.");
                    }
                    break;

                case 5:
                    if (menu.isEmpty()) {
                        System.out.println("Menu trống, giá trị trung bình bằng 0 VND.");
                        break;
                    }
                    double totalSum = 0;
                    for (Drink d : menu) {
                        totalSum += d.getPrice();
                    }
                    double average = totalSum / menu.size();
                    System.out.println("\n--- THÔNG KÊ HỆ THỐNG ---");
                    System.out.println(" + Tổng số lượng món trong danh mục: " + menu.size());
                    System.out.println(" + Giá tiền trung bình của một món: " + String.format("%,.0f", average) + " VND");
                    break;

                case 6:
                    System.out.println("Đã đăng xuất khỏi hệ thống CoffeeShop Pro!");
                    System.exit(0);

                default:
                    System.out.println("Vui lòng nhập tùy chọn hợp lệ từ số 1 đến số 6!");
            }
        }
    }
}
