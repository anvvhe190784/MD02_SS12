package org.example;

public class Lecturer extends Staff implements ICapability {
    private int teachingHours;

    public Lecturer(String id, String name, double baseSalary, int teachingHours) {
        super(id, name, baseSalary);
        this.teachingHours = teachingHours;
    }

    public void setTeachingHours(int teachingHours) { this.teachingHours = teachingHours; }

    @Override
    public double calculateTotalSalary() {
        return baseSalary + (teachingHours * 200000);
    }

    @Override
    public void checkPerformance() {
        if (teachingHours >= 40) {
            System.out.println(" -> Đánh giá: Giảng viên xuất sắc (Vượt giờ dạy).");
        } else {
            System.out.println(" -> Đánh giá: Giảng viên hoàn thành nhiệm vụ.");
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println(" | Giờ dạy: " + teachingHours + " -> Tổng lương: " + String.format("%,.0f", calculateTotalSalary()) + " VND");
    }
}