package model;

import java.time.LocalDateTime;

public class Order {
    private int orderId;
    private int customerId;
    private int userId;
    private LocalDateTime orderDate;
    private String status;

    public Order(int orderId, int customerId, int userId,
                 LocalDateTime orderDate, String status) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.userId = userId;
        this.orderDate = orderDate;
        this.status = status;
    }

    public int getOrderId()             { return orderId; }
    public int getCustomerId()          { return customerId; }
    public int getUserId()              { return userId; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public String getStatus()           { return status; }

    public void setCustomerId(int customerId) { this.customerId = customerId; }
    public void setStatus(String status)      { this.status = status; }
}