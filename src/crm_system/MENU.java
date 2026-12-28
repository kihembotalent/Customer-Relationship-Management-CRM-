package crm_system;

import javax.swing.*;

public class MENU extends JFrame {

    public MENU() {
        setTitle("CRM System - Main Menu");
        setSize(500, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JMenuBar bar = new JMenuBar();

        JMenu file = new JMenu("File");
        JMenuItem logout = new JMenuItem("Logout");
        JMenuItem exit = new JMenuItem("Exit");
        file.add(logout);
        file.add(exit);

        JMenu manage = new JMenu("Manage");
        JMenuItem customers  = new JMenuItem("Customers");
        JMenuItem products   = new JMenuItem("Products");
        JMenuItem orders     = new JMenuItem("Orders");
        JMenuItem orderItems = new JMenuItem("Order Items");
        JMenuItem payments   = new JMenuItem("Payments");
        JMenuItem shipping   = new JMenuItem("Shipping");
        JMenuItem tickets    = new JMenuItem("Support Tickets");
        JMenuItem employees  = new JMenuItem("Employees");
        JMenuItem suppliers  = new JMenuItem("Suppliers");
        JMenuItem reports = new JMenuItem("Reports");
        JMenuItem serverItem = new JMenuItem("Server");
        JMenuItem clientItem = new JMenuItem("Client");
        manage.add(customers);
        manage.add(products);
        manage.add(orders);
        manage.add(orderItems);
        manage.add(payments);
        manage.add(shipping);
        manage.add(tickets);
        manage.add(employees);
        manage.add(suppliers);
        manage.add(reports);
        manage.add(serverItem);
        manage.add(clientItem);

        bar.add(file);
        bar.add(manage);
        setJMenuBar(bar);

        logout.addActionListener(e -> {
            new Login().setVisible(true);
            dispose();
        });
        exit.addActionListener(e -> System.exit(0));

        customers.addActionListener(e -> new CUSTOMER().setVisible(true));
        products.addActionListener(e -> new PRODUCT().setVisible(true));
        orders.addActionListener(e -> new ORDERS().setVisible(true));
        orderItems.addActionListener(e -> new ORDERITEMS().setVisible(true));
        payments.addActionListener(e -> new PAYMENTS().setVisible(true));
        shipping.addActionListener(e -> new SHIPPING().setVisible(true));
        tickets.addActionListener(e -> new TICKETS().setVisible(true));
        employees.addActionListener(e -> new EMPLOYEE().setVisible(true));
        suppliers.addActionListener(e -> new SUPPLIERS().setVisible(true));
        reports.addActionListener(e -> new REPORT().setVisible(true));
        serverItem.addActionListener(e -> new Server().setVisible(true));
        clientItem.addActionListener(e -> {
            Client c = new Client();
            c.setVisible(true);
            c.setLocationRelativeTo(null);
            new Thread(() -> c.go()).start();   // connect to the server in the background
        });
    }   

    
}