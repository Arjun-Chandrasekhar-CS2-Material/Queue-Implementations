package queue;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;

/**
 * JUnit test suite for the LinkedQueue class.
 */
public class LinkedQueueTest {

    private LinkedQueue<Integer> queue;

    @BeforeEach
    void setUp() {
        queue = new LinkedQueue<>();
    }

    @Test
    void testNewQueueIsEmpty() {
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    @Test
    void testEnqueueSingleElement() {
        queue.enqueue(10);
        assertFalse(queue.isEmpty());
        assertEquals(1, queue.size());
        assertEquals(10, queue.peek());
    }

    @Test
    void testEnqueueMultipleElements() {
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        assertEquals(3, queue.size());
        assertEquals(10, queue.peek());
    }

    @Test
    void testDequeueSingleElement() {
        queue.enqueue(10);
        int removed = queue.dequeue();
        assertEquals(10, removed);
        assertTrue(queue.isEmpty());
    }

    @Test
    void testDequeueMultipleElements() {
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        assertEquals(10, queue.dequeue());
        assertEquals(20, queue.dequeue());
        assertEquals(30, queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    @Test
    void testPeekDoesNotRemoveElement() {
        queue.enqueue(10);
        assertEquals(10, queue.peek());
        assertEquals(1, queue.size());
    }

    @Test
    void testDequeueEmptyQueueThrowsException() {
        assertThrows(NoSuchElementException.class, () -> queue.dequeue());
    }

    @Test
    void testPeekEmptyQueueThrowsException() {
        assertThrows(NoSuchElementException.class, () -> queue.peek());
    }

    @Test
    void testEnqueueNullThrowsException() {
        assertThrows(NullPointerException.class, () -> queue.enqueue(null));
    }
}
