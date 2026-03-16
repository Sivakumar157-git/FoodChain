package foodchain.model;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private int orderId;
    private int tableId;
    private List<MenuItem> items;
    private String status;

    public Order(int orderId, int tableId) {

        this.orderId = orderId;
        this.tableId = tableId;
        this.items = new ArrayList<>();
        this.status = "Ordered";
    }

    public int getOrderId() {
        return orderId;
    }

    public int getTableId() {
        return tableId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public List<MenuItem> getItems() {
        return items;
    }

    public void displayItems() {

        for(MenuItem item : items) {
            System.out.println(item);
        }
    }

    public String toString() {
        return "OrderID: " + orderId + " Table: " + tableId + " Status: " + status;
    }
}