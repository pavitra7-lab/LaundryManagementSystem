package model;

public class OrderItem {
    private int itemId;
    private int orderId;
    private int serviceId;
    private double weightKg;
    private double subtotal;

    public OrderItem(int itemId, int orderId, int serviceId,
                     double weightKg, double subtotal) {
        this.itemId = itemId;
        this.orderId = orderId;
        this.serviceId = serviceId;
        this.weightKg = weightKg;
        this.subtotal = subtotal;
    }

    public int getItemId()      { return itemId; }
    public int getOrderId()     { return orderId; }
    public int getServiceId()   { return serviceId; }
    public double getWeightKg() { return weightKg; }
    public double getSubtotal() { return subtotal; }

    public void setServiceId(int serviceId)   { this.serviceId = serviceId; }
    public void setWeightKg(double weightKg)  { this.weightKg = weightKg; }
    public void setSubtotal(double subtotal)  { this.subtotal = subtotal; }
}