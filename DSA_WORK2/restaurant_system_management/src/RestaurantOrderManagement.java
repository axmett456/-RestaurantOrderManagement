

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class RestaurantOrderManagement {

    static Scanner input = new Scanner(System.in);
    static Queue<Order> orders = new LinkedList<>();

    // Order Class
    static class Order {
        int orderID;
        String customerName;
        String foodName;
        double price;

        Order(int orderID, String customerName,
              String foodName, double price) {

            this.orderID = orderID;
            this.customerName = customerName;
            this.foodName = foodName;
            this.price = price;
        }

        // Display Order Information
        void displayOrder() {
            System.out.println("----------------------------");
            System.out.println("Order ID: " + orderID);
            System.out.println("Customer: " + customerName);
            System.out.println("Food Name: " + foodName);
            System.out.println("Price: $" + price);
            System.out.println("----------------------------");
        }
    }

    // 1. Add New Order
    static void addOrder() {

        try {
            System.out.print("Enter Order ID: ");
            int id = Integer.parseInt(input.nextLine());

            // Check Duplicate ID
            for (Order order : orders) {
                if (order.orderID == id) {
                    System.out.println("Order ID already exists!");
                    return;
                }
            }

            System.out.print("Enter Customer Name: ");
            String customer = input.nextLine();

            System.out.print("Enter Food Name: ");
            String food = input.nextLine();

            System.out.print("Enter Price: ");
            double price = Double.parseDouble(input.nextLine());

            if (id <= 0 || customer.trim().isEmpty()
                    || food.trim().isEmpty() || price < 0) {
                System.out.println("Invalid order information!");
                return;
            }

            Order newOrder = new Order(id, customer, food, price);

            orders.offer(newOrder);

            System.out.println("Order added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numbers!");
        }
    }

    // 2. Display All Orders
    static void displayAllOrders() {

        if (orders.isEmpty()) {
            System.out.println("No pending orders!");
            return;
        }

        System.out.println("\n---- ALL PENDING ORDERS ----");

        for (Order order : orders) {
            order.displayOrder();
        }
    }

    // 3. Display First Order
    static void displayFirstOrder() {

        if (orders.isEmpty()) {
            System.out.println("No pending orders!");
            return;
        }

        System.out.println("\n----- FIRST ORDER ------");
        orders.peek().displayOrder();
    }

    // 4. Display Last Order
    static void displayLastOrder() {

        if (orders.isEmpty()) {
            System.out.println("No pending orders!");
            return;
        }

        Order last = ((LinkedList<Order>) orders).getLast();

        System.out.println("\n----- LAST ORDER -----");
        last.displayOrder();
    }

    // 5. Process First Order
    static void processFirstOrder() {

        if (orders.isEmpty()) {
            System.out.println("no order to process");
            return;
        }

        Order processed = orders.poll();

        System.out.println("\n order precessed successfully");
        processed.displayOrder();
    }

    // 6. Count Pending Orders
    static void countPendingOrders() {

        System.out.println(
                "Total Pending Orders: " + orders.size()
        );
    }

    // 7. Display Remaining Orders
    static void remainingOrders() {

        if (orders.isEmpty()) {
            System.out.println("no remaining orders!");
            return;
        }

        System.out.println("\n ---- REMAINING ORDERS -----");

        System.out.println("Remaining Orders: " + orders.size());

        for (Order order : orders) {
            order.displayOrder();
        }
    }

    // 8. Clear All Orders
    static void clearAllOrders() {

        if (orders.isEmpty()) {
            System.out.println("Queue is already empty!");
            return;
        }

        orders.clear();

        System.out.println("All orders cleared successfully!");
    }

    // Main Method
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println(" RESTAURANT ORDER MANAGEMENT");
            System.out.println("================================");

            System.out.println("1. Add New Order");
            System.out.println("2. Display All Orders");
            System.out.println("3. Display First Order");
            System.out.println("4. Display Last Order");
            System.out.println("5. Process First Order");
            System.out.println("6. Count Pending Orders");
            System.out.println("7. Remaining Orders");
            System.out.println("8. Clear All Orders");
            System.out.println("0. Exit");

            System.out.println("================================");
            System.out.print("Enter Your Choice: ");

            try {
                choice = Integer.parseInt(input.nextLine());

                switch (choice) {

                    case 1:
                        addOrder();
                        break;

                    case 2:
                        displayAllOrders();
                        break;

                    case 3:
                        displayFirstOrder();
                        break;

                    case 4:
                        displayLastOrder();
                        break;

                    case 5:
                        processFirstOrder();
                        break;

                    case 6:
                        countPendingOrders();
                        break;

                    case 7:
                        remainingOrders();
                        break;

                    case 8:
                        clearAllOrders();
                        break;

                    case 0:
                        System.out.println(
                                "Thank you for using Restaurant Order Management!"
                        );
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } catch (NumberFormatException e) {
                choice = -1;
                System.out.println("Please enter a valid menu number!");
            }

        } while (choice != 0);

    }
}