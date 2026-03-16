package foodchain.datastructures;

import java.util.Stack;

import foodchain.model.MenuItem;

public class OrderStack {

    private Stack<MenuItem> stack;

    public OrderStack() {
        stack = new Stack<>();
    }

    public void pushItem(MenuItem item) {
        stack.push(item);
    }

    public MenuItem popItem() {

        if(stack.isEmpty()) {
            return null;
        }

        return stack.pop();
    }
}