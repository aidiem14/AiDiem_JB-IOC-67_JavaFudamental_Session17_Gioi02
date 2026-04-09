package model.entity;
import java.time.LocalDate;
public class Order {
    private int id;
    private int customerId; // Lưu ID theo đúng thiết kế CSDL
    private LocalDate orderDate;
    private double totalAmount;
    public Order() {}
    public Order(int id, int customerId, LocalDate orderDate, double totalAmount) { this.id = id; this.customerId = customerId; this.orderDate = orderDate; this.totalAmount = totalAmount; }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }
    public LocalDate getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
}