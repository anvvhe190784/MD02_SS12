package org.example;

public class AdminStaff extends Staff implements ICapability {
    private double bonus;

    public AdminStaff(String id, String name, double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    public void setBonus(double bonus) { this.bonus = bonus; }

    @Override
    public double calculateTotalSalary() {
        return baseSalary + bonus;
    }

    @Override
    public void checkPerformance() {
        if (bonus > 2000000) {
            System.out.println(" -> Đánh giá: Nhân viên hoàn thành xuất sắc KPI.");
        } else {
            System.out.println(" -> Đánh giá: Nhân viên đạt yêu cầu công việc.");
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println(" | Tiền thưởng: " + String.format("%,.0f", bonus) + " -> Tổng lương: " + String.format("%,.0f", calculateTotalSalary()) + " VND");
    }
}