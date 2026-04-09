package model.dto;

import java.time.LocalDate;

public class OrderDTO {
    private int id;
    private String customerName; // Ở DTO ta cần TÊN chứ không cần ID
    private LocalDate orderDate;
    private double totalAmount;

    public OrderDTO(int id, String customerName, LocalDate orderDate, double totalAmount) {
        this.id = id;
        this.customerName = customerName;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
    }

    @Override
    public String toString() {
        return String.format("Mã đơn: %-3d | Khách hàng: %-20s | Ngày đặt: %s | Tổng tiền: %,.0f VNĐ",
                id, customerName, orderDate, totalAmount);
    }
}