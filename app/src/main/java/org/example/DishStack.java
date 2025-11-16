package org.example;

public class DishStack {

    private Dish[] stack;
    private int top;

    public DishStack() {
        stack = new Dish[10]; 
        top = 0;              
    }

    public void push(Dish dish) {
        if (top == stack.length) {
            System.out.println("Stack is full. Cannot push.");
            return;
        }
        stack[top] = dish;
        top++;
    }

    public Dish pop() {
        if (top == 0) {
            System.out.println("Stack is empty. Cannot pop.");
            return null;
        }
        top--;
        Dish removed = stack[top];
        stack[top] = null; // not required, but keeps array clean
        return removed;
    }

    public Dish peek() {
        if (top == 0) {
            System.out.println("Stack is empty. Cannot peek.");
            return null;
        }
        return stack[top - 1];
    }

    public int size() {
        return top;
    }
}