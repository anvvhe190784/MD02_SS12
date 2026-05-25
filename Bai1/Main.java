package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Staff[] list = new Staff[100];
        int count = 0;

        while (true) {
            System.out.println("\n===== HỆ THỐNG QUẢN LÝ NHÂN SỰ EDUCAREER =====");
            System.out.println("1. Thêm mới nhân sự (Lecturer / AdminStaff)");
            System.out.println("2. Hiển thị danh sách và tính lương");
            System.out.println("3. Cập nhật thông tin theo ID");
            System.out.println("4. Xóa nhân sự theo ID");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng (1-5): ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Chọn loại nhân sự (1 - Giảng viên, 2 - Hành chính): ");
                    int type = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhập ID: ");
                    String id = sc.nextLine();
                    System.out.print("Nhập Họ tên: ");
                    String name = sc.nextLine();
                    System.out.print("Nhập Lương cơ bản: ");
                    double baseSalary = Double.parseDouble(sc.nextLine());

                    if (type == 1) {
                        System.out.print("Nhập số giờ dạy: ");
                        int hours = Integer.parseInt(sc.nextLine());
                        list[count++] = new Lecturer(id, name, baseSalary, hours);
                        System.out.println("Thêm giảng viên thành công!");
                    } else if (type == 2) {
                        System.out.print("Nhập tiền thưởng KPI: ");
                        double bonus = Double.parseDouble(sc.nextLine());
                        list[count++] = new AdminStaff(id, name, baseSalary, bonus);
                        System.out.println("Thêm nhân viên hành chính thành công!");
                    } else {
                        System.out.println("Lựa chọn không hợp lệ!");
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("Danh sách trống!");
                        break;
                    }
                    System.out.println("\n--- DANH SÁCH NHÂN SỰ ---");
                    for (int i = 0; i < count; i++) {
                        list[i].displayInfo();
                        if (list[i] instanceof ICapability) {
                            ((ICapability) list[i]).checkPerformance();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Nhập ID cần cập nhật: ");
                    String searchId = sc.nextLine();
                    int foundIdx = -1;
                    for (int i = 0; i < count; i++) {
                        if (list[i].getId().equalsIgnoreCase(searchId)) {
                            foundIdx = i;
                            break;
                        }
                    }
                    if (foundIdx == -1) {
                        System.out.println("Không tìm thấy nhân sự có ID này!");
                    } else {
                        System.out.print("Nhập tên mới: ");
                        list[foundIdx].setName(sc.nextLine());
                        System.out.print("Nhập lương cơ bản mới: ");
                        list[foundIdx].setBaseSalary(Double.parseDouble(sc.nextLine()));

                        if (list[foundIdx] instanceof Lecturer) {
                            System.out.print("Nhập số giờ dạy mới: ");
                            ((Lecturer) list[foundIdx]).setTeachingHours(Integer.parseInt(sc.nextLine()));
                        } else if (list[foundIdx] instanceof AdminStaff) {
                            System.out.print("Nhập tiền thưởng mới: ");
                            ((AdminStaff) list[foundIdx]).setBonus(Double.parseDouble(sc.nextLine()));
                        }
                        System.out.println("Cập nhật dữ liệu hoàn tất!");
                    }
                    break;

                case 4:
                    System.out.print("Nhập ID cần xóa: ");
                    String deleteId = sc.nextLine();
                    int deleteIdx = -1;
                    for (int i = 0; i < count; i++) {
                        if (list[i].getId().equalsIgnoreCase(deleteId)) {
                            deleteIdx = i;
                            break;
                        }
                    }
                    if (deleteIdx == -1) {
                        System.out.println("Không tìm thấy nhân sự có ID này!");
                    } else {
                        for (int i = deleteIdx; i < count - 1; i++) {
                            list[i] = list[i + 1];
                        }
                        list[count - 1] = null;
                        count--;
                        System.out.println("Đã xóa nhân sự khỏi hệ thống thành công!");
                    }
                    break;

                case 5:
                    System.out.println("Cảm ơn thầy/cô đã sử dụng hệ thống EduCareer!");
                    System.exit(0);

                default:
                    System.out.println("Vui lòng chọn đúng số từ 1 đến 5!");
            }
        }
    }
}