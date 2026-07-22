package queue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class QueueTest {
    private Queue queue;

    @BeforeEach
    void setUp() {
        queue = new Queue();
    }

    @Test
    public void newQueueIsEmptyTest() {
        assertTrue(queue.isEmpty());
    }

    @Test
    public void addX_QueueIsNotEmpty() {
        queue.add("Merlin");
        assertFalse(queue.isEmpty());
    }

    @Test
    public void addX_QueueIsFull() {
        queue.add("A");
        queue.add("B");
        queue.add("C");
        queue.add("D");
        queue.add("E");

        assertThrows(
                IllegalStateException.class, () -> queue.add("F")
        );
    }

    @Test
    public void addEmptyValueToQueue() {
        assertThrows(
                NullPointerException.class, () -> queue.add(null)
        );
    }
}
