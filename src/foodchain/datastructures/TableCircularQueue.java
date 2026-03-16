package foodchain.datastructures;

public class TableCircularQueue {

    private int[] tables;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    public TableCircularQueue(int capacity) {

        this.capacity = capacity;
        tables = new int[capacity];

        front = -1;
        rear = -1;
        size = 0;
    }

    public void addTable(int tableId) {

        if(size == capacity)
            return;

        if(front == -1)
            front = 0;

        rear = (rear + 1) % capacity;

        tables[rear] = tableId;
        size++;
    }

    public int assignTable() {

        if(size == 0)
            return -1;

        int table = tables[front];

        front = (front + 1) % capacity;
        size--;

        if(size == 0)
            front = rear = -1;

        return table;
    }

    public void displayTables() {

        if(size == 0) {
            System.out.println("No tables available");
            return;
        }

        int i = front;

        for(int count = 0; count < size; count++) {

            System.out.println("Table " + tables[i]);
            i = (i + 1) % capacity;
        }
    }
}