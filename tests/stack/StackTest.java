package stack;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StackTest {

    private Stack stack;

    @BeforeEach
    void setUp() {
        stack = new Stack();
    }

    @Test
    public void newStackIsEmptyTest() {
        assertTrue(stack.isEmpty());
    }

    @Test
    public void pushX_stackIsNotEmpty() {
        stack.push("Merlin");
        assertFalse(stack.isEmpty());
    }

    @Test
    public void pushX_popX_stackIsEmptyTest() {
        stack.push("Merlin");
        stack.pop();
        assertTrue(stack.isEmpty());
    }

    @Test
    public void pushX_popReturnsXTest() {
        stack.push("Don paps");
        assertEquals("Don paps", stack.pop());
    }

    @Test
    public void pushXY_popTwice_TestIsEmpty() {
        stack.push("Don");
        stack.push("Paps");
        stack.pop();
        stack.pop();
        assertTrue(stack.isEmpty());
    }

    @Test
    public void pushXY_popTwice_TestIsNotEmpty() {
        stack.push("Don");
        stack.push("Paps");
        stack.pop();
        assertFalse(stack.isEmpty());
    }

    @Test
    public void pushXY_popTwice_returnsYXTest() {
        stack.push("Don");
        stack.push("Paps");

        assertEquals("Paps", stack.pop());
        assertEquals("Don", stack.pop());
    }

    @Test
    public void pushXY_popThrice_throwExceptionTest() {
        stack.push("Don");
        stack.push("Paps");

        stack.pop();
        stack.pop();
        assertThrows(IllegalArgumentException.class, () -> stack.pop());
    }

    @Test
    public void pushXYZ_peekReturnsZTest() {

        stack.push("Don");
        stack.push("Paps");
        stack.push("Guinevere");

        assertEquals("Guinevere", stack.peek());
    }

    @Test
    public void peekOnEmptyStack_throwsExceptionTest() {
        assertThrows(IllegalArgumentException.class, () -> stack.peek());
    }
}
