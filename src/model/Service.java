package model;

public class Service {
    private int serviceId;
    private String serviceName;
    private double pricePerKg;

    public Service(int serviceId, String serviceName, double pricePerKg) {
        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.pricePerKg = pricePerKg;
    }

    public int getServiceId()      { return serviceId; }
    public String getServiceName() { return serviceName; }
    public double getPricePerKg()  { return pricePerKg; }

    public void setServiceName(String serviceName) { this.serviceName = serviceName; }
    public void setPricePerKg(double pricePerKg)   { this.pricePerKg = pricePerKg; }
}
