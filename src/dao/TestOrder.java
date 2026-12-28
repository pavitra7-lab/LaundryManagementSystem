package dao;

import model.Customer;
import model.Order;
import model.User;

public class TestOrder {
    public static void main(String[] args) throws Exception {
        UserDAO userDao = new UserDAO();
        CustomerDAO customerDao = new CustomerDAO();
        OrderDAO orderDao = new OrderDAO();
        String id = String.valueOf(System.currentTimeMillis()); // unique each run

        // User
        userDao.add(new User(0, "staff" + id, "test123", "STAFF"));
        User u = userDao.search("staff" + id).get(0);
        System.out.println("Login works: " + userDao.login("staff" + id, "test123"));

        // Customer
        customerDao.add(new Customer(0, "Cust" + id, "0123456789", "Melaka"));
        Customer c = customerDao.search("Cust" + id).get(0);

        // Order
        orderDao.add(new Order(0, c.getCustomerId(), u.getUserId(), null, null));
        Order o = orderDao.search("Cust" + id).get(0);
        System.out.println("Order status: " + o.getStatus());

        o.setStatus("WASHING");
        orderDao.update(o);
        System.out.println("Updated: " + orderDao.search("Cust" + id).get(0).getStatus());

        orderDao.softDelete(o.getOrderId());
        System.out.println("Found after delete: " + orderDao.search("Cust" + id).size());

        // Tidy up test data
        customerDao.softDelete(c.getCustomerId());
        userDao.softDelete(u.getUserId());
    }
}