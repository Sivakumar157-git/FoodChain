package foodchain.datastructures;

class Node {

    String stage;
    Node next;

    Node(String stage) {
        this.stage = stage;
        this.next = null;
    }
}

public class OrderStageLinkedList {

    private Node head;

    public void addStage(String stage) {
        Node newNode = new Node(stage);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    public void displayStages() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.stage);

            if (temp.next != null) {
                System.out.print(" → ");
            }

            temp = temp.next;
        }

        System.out.println();
    }
}