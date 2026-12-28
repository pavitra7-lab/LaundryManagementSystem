package dao;

import model.*;

public class TestOrderItem {
    public static void main(String[] args) throws Exception {
        String id = String.valueOf(System.currentTimeMillis());
        UserDAO userDao = new UserDAO();
        CustomerDAO customerDao = new CustomerDAO();
        ServiceDAO serviceDao = new ServiceDAO();
        OrderDAO orderDao = new OrderDAO();
        OrderItemDAO itemDao = new OrderItemDAO();

        // Records the item depends on
        userDao.add(new User(0, "staff" + id, "test123", "STAFF"));
        User u = userDao.search("staff" + id).get(0);
        customerDao.add(new Customer(0, "Cust" + id, "0123456789", "Melaka"));
        Customer c = customerDao.search("Cust" + id).get(0);
        serviceDao.add(new Service(0, "Wash" + id, 5.00));
        Service s = serviceDao.search("Wash" + id).get(0);
        orderDao.add(new Order(0, c.getCustomerId(), u.getUserId(), null, null));
        Order o = orderDao.search("Cust" + id).get(0);

        // Add and view
        itemDao.add(new OrderItem(0, o.getOrderId(), s.getServiceId(), 2.0, 10.00));
        OrderItem i = itemDao.viewByOrder(o.getOrderId()).get(0);
        System.out.println("Subtotal: " + i.getSubtotal());

        // Update
        i.setWeightKg(3.0);
        i.setSubtotal(15.00);
        itemDao.update(i);
        System.out.println("Updated: " + itemDao.viewByOrder(o.getOrderId()).get(0).getSubtotal());

        // Hidden after order is soft deleted
        orderDao.softDelete(o.getOrderId());
        System.out.println("Items after delete: " + itemDao.viewByOrder(o.getOrderId()).size());

        // Tidy up
        serviceDao.softDelete(s.getServiceId());
        customerDao.softDelete(c.getCustomerId());
        userDao.softDelete(u.getUserId());
    }
}