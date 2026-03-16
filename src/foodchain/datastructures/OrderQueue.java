package foodchain.datastructures;

import java.util.LinkedList;
import java.util.Queue;

import foodchain.model.Order;

public class OrderQueue {

    private Queue<Order> queue;

    public OrderQueue() {
        queue = new LinkedList<>();
    }

    public void enqueue(Order order) {
        queue.add(order);
    }

    public Order dequeue() {
        return queue.poll();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void displayQueue() {

        if(queue.isEmpty()) {
            System.out.println("Kitchen queue is empty");
            return;
        }

        for(Order order : queue) {
            System.out.println(order);
        }
    }
}