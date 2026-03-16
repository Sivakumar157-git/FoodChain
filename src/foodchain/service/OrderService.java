package foodchain.service;

import foodchain.datastructures.OrderStack;
import foodchain.model.MenuItem;
import foodchain.model.Order;

public class OrderService {

    private OrderStack stack = new OrderStack();

    public Order createOrder(int orderId, int tableId) {

        Order order = new Order(orderId,tableId);

        System.out.println("Order created successfully");

        return order;
    }

    public void addItem(Order order,MenuItem item) {

        if(item == null) {

            System.out.println("Invalid Item");
            return;
        }

        order.addItem(item);
        stack.pushItem(item);

        System.out.println(item.getItemName()+" added to order");
    }

    public void undoLastItem(Order order) {

        MenuItem removed = stack.popItem();

        if(removed==null) {

            System.out.println("Nothing to undo");
            return;
        }

        order.getItems().remove(removed);

        System.out.println("Removed item: "+removed.getItemName());
    }
}