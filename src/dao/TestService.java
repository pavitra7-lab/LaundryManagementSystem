package dao;

import java.util.List;
import model.Service;

public class TestService {
    public static void main(String[] args) throws Exception {
        ServiceDAO dao = new ServiceDAO();

        // Add
        dao.add(new Service(0, "Test Wash", 5.00));

        // Search
        List<Service> found = dao.search("Test Wash");
        Service s = found.get(0);
        System.out.println("Added: " + s.getServiceId() + " " + s.getServiceName());

        // Update
        s.setPricePerKg(6.50);
        dao.update(s);
        System.out.println("New price: " + dao.search("Test Wash").get(0).getPricePerKg());

        // Soft delete
        dao.softDelete(s.getServiceId());
        System.out.println("Found after delete: " + dao.search("Test Wash").size());
    }
}