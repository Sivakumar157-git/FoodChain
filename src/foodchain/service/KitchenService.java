package foodchain.service;

import foodchain.datastructures.OrderQueue;
import foodchain.datastructures.OrderStageLinkedList;
import foodchain.model.Order;

public class KitchenService {

    private OrderQueue kitchenQueue = new OrderQueue();

    public void addOrder(Order order) {

        kitchenQueue.enqueue(order);

        System.out.println("Order " + order.getOrderId() + " added to kitchen queue");
    }

    public void prepareNextOrder() {

        Order order = kitchenQueue.dequeue();

        if(order == null) {

            System.out.println("No orders in queue");
            return;
        }

        System.out.println("Preparing Order " + order.getOrderId());

        // Linked List for order stages
        OrderStageLinkedList stages = new OrderStageLinkedList();

        stages.addStage("Ordered");
        stages.addStage("Cooking");
        stages.addStage("Ready");
        stages.addStage("Served");

        System.out.println("Order Workflow:");
        stages.displayStages();

        order.setStatus("Ready");
    }

    public void showKitchenQueue() {

        kitchenQueue.displayQueue();
    }
}