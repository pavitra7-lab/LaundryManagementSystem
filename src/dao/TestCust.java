package dao;

import java.util.List;
import model.Customer;

public class TestCust {
    public static void main(String[] args) throws Exception {
        CustomerDAO dao = new CustomerDAO();

        // Add
        dao.add(new Customer(0, "Test Ali", "0123456789", "Melaka"));

        // Search
        List<Customer> found = dao.search("Test Ali");
        Customer c = found.get(0);
        System.out.println("Added: " + c.getCustomerId() + " " + c.getName());

        // Update
        c.setPhone("0199999999");
        dao.update(c);
        System.out.println("New phone: " + dao.search("Test Ali").get(0).getPhone());

        // Soft delete
        dao.softDelete(c.getCustomerId());
        System.out.println("Found after delete: " + dao.search("Test Ali").size());
    }
}