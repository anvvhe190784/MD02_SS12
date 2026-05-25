package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AssetManager manager = new AssetManager();

        while (true) {
            System.out.println("\n===== HỆ THỐNG QUẢN LÝ TÀI SẢN TECHASSET =====");
            System.out.println("1. Nhập tài sản mới");
            System.out.println("2. Xuất báo cáo tài sản sau khấu hao");
            System.out.println("3. Tìm kiếm tài sản (Theo Mã hoặc Theo Giá gốc)");
            System.out.println("4. Sửa giá mua gốc của tài sản");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng (1-5): ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Chọn loại tài sản (1 - Máy tính, 2 - Thiết bị mạng): ");
                    int type = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhập mã tài sản: ");
                    String code = sc.nextLine();
                    System.out.print("Nhập tên tài sản: ");
                    String name = sc.nextLine();
                    System.out.print("Nhập giá mua gốc: ");
                    double price = Double.parseDouble(sc.nextLine());

                    if (type == 1) {
                        System.out.print("Nhập dung lượng RAM (GB): ");
                        int ram = Integer.parseInt(sc.nextLine());
                        System.out.print("Nhập loại CPU: ");
                        String cpu = sc.nextLine();
                        manager.addAsset(new Computer(code, name, price, ram, cpu));
                    } else if (type == 2) {
                        System.out.print("Nhập số lượng cổng cắm (Ports): ");
                        int ports = Integer.parseInt(sc.nextLine());
                        manager.addAsset(new NetworkDevice(code, name, price, ports));
                    } else {
                        System.out.println("Loại tài sản lựa chọn không hợp lệ!");
                    }
                    break;

                case 2:
                    System.out.print("Nhập số năm sử dụng thực tế để tính khấu hao: ");
                    int years = Integer.parseInt(sc.nextLine());
                    manager.generateReport(years);
                    break;

                case 3:
                    System.out.print("Bạn muốn tìm kiếm theo tiêu chí nào? (1 - Tìm theo Mã, 2 - Tìm theo Giá sàn): ");
                    int searchType = Integer.parseInt(sc.nextLine());
                    if (searchType == 1) {
                        System.out.print("Nhập mã tài sản cần tìm: ");
                        String searchCode = sc.nextLine();
                        Asset foundAsset = manager.search(searchCode);
                        if (foundAsset != null) {
                            System.out.println("-> Kết quả tìm thấy:");
                            foundAsset.displayInfo();
                        } else {
                            System.out.println("Không tồn tại tài sản có mã này!");
                        }
                    } else if (searchType == 2) {
                        System.out.print("Nhập mức giá mua gốc tối thiểu: ");
                        double minPrice = Double.parseDouble(sc.nextLine());
                        manager.search(minPrice);
                    } else {
                        System.out.println("Lựa chọn tiêu chí không đúng!");
                    }
                    break;

                case 4:
                    System.out.print("Nhập mã tài sản cần sửa lại giá mua: ");
                    String editCode = sc.nextLine();
                    Asset editAsset = manager.search(editCode);
                    if (editAsset != null) {
                        System.out.print("Nhập giá trị mua gốc mới cập nhật: ");
                        double newPrice = Double.parseDouble(sc.nextLine());
                        editAsset.setPurchasePrice(newPrice);
                        System.out.println("Đã cập nhật lại giá gốc thành công!");
                    } else {
                        System.out.println("Không tìm thấy mã tài sản cần chỉnh sửa.");
                    }
                    break;

                case 5:
                    System.out.println("Cảm ơn đã sử dụng phần mềm TechAsset!");
                    System.exit(0);

                default:
                    System.out.println("Vui lòng nhập đúng số từ 1 đến 5!");
            }
        }
    }
}