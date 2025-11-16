package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DishStackTest {

    @Test
    public void testPushAndSize() {
        DishStack stack = new DishStack();
        assertEquals(0, stack.size());

        stack.push(new Dish("Test"));
        assertEquals(1, stack.size());
    }

    @Test
    public void testPeek() {
        DishStack stack = new DishStack();
        Dish dish = new Dish("Top Dish");

        stack.push(dish);
        assertEquals("Top Dish", stack.peek().getDescription());
    }

    @Test
    public void testPop() {
        DishStack stack = new DishStack();
        Dish dish = new Dish("To Pop");

        stack.push(dish);
        Dish removed = stack.pop();
        assertEquals("To Pop", removed.getDescription());
        assertEquals(0, stack.size());
    }

    @Test
    public void testPopEmpty() {
        DishStack stack = new DishStack();
        assertNull(stack.pop());
    }

    @Test
    public void testPeekEmpty() {
        DishStack stack = new DishStack();
        assertNull(stack.peek());
    }
}
