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
    void testEnqueuePreservesSizeAsElementsAreAdded() {
        queue.enqueue(10);
        assertEquals(1, queue.size());
        queue.enqueue(20);
        assertEquals(2, queue.size());
        queue.enqueue(30);
        assertEquals(3, queue.size());
    }

    @Test
    void testEnqueueAfterDequeuePreservesOrder() {
        queue.enqueue(10);
        queue.enqueue(20);
        assertEquals(10, queue.dequeue());
        queue.enqueue(30);
        assertEquals(20, queue.dequeue());
        assertEquals(30, queue.dequeue());
    }

    @Test
    void testEnqueueAfterQueueBecomesEmpty() {
        queue.enqueue(10);
        assertEquals(10, queue.dequeue());
        queue.enqueue(20);
        assertFalse(queue.isEmpty());
        assertEquals(1, queue.size());
        assertEquals(20, queue.peek());
        assertEquals(20, queue.dequeue());
        assertTrue(queue.isEmpty());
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
    void testDequeuePreservesSizeAsElementsAreRemoved() {
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        assertEquals(10, queue.dequeue());
        assertEquals(2, queue.size());
        assertEquals(20, queue.dequeue());
        assertEquals(1, queue.size());
        assertEquals(30, queue.dequeue());
        assertEquals(0, queue.size());
    }

    @Test
    void testDequeueAndEnqueueMultipleTimes() {
        queue.enqueue(10);
        queue.enqueue(20);
        assertEquals(10, queue.dequeue());
        queue.enqueue(30);
        assertEquals(20, queue.dequeue());
        queue.enqueue(40);
        assertEquals(30, queue.dequeue());
        assertEquals(40, queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    @Test
    void testDequeueEmptyQueueAfterRemovingAllElementsThrowsException() {
        queue.enqueue(10);
        queue.dequeue();
        assertThrows(NoSuchElementException.class, () -> queue.dequeue());
    }

    @Test
    void testPeekDoesNotRemoveElement() {
        queue.enqueue(10);
        assertEquals(10, queue.peek());
        assertEquals(1, queue.size());
    }

    @Test
    void testPeekMultipleElementsReturnsFront() {
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        assertEquals(10, queue.peek());
        assertEquals(3, queue.size());
        assertEquals(10, queue.peek());
    }

    @Test
    void testPeekAfterDequeueReturnsNewFront() {
        queue.enqueue(10);
        queue.enqueue(20);
        assertEquals(10, queue.dequeue());
        assertEquals(20, queue.peek());
        assertEquals(1, queue.size());
    }

    @Test
    void testPeekEmptyQueueAfterRemovingAllElementsThrowsException() {
        queue.enqueue(10);
        queue.dequeue();
        assertThrows(NoSuchElementException.class, () -> queue.peek());
    }

    @Test
    void testIsEmptyChangesAsElementsAreAddedAndRemoved() {
        assertTrue(queue.isEmpty());
        queue.enqueue(10);
        assertFalse(queue.isEmpty());
        queue.enqueue(20);
        assertFalse(queue.isEmpty());
        queue.dequeue();
        assertFalse(queue.isEmpty());
        queue.dequeue();
        assertTrue(queue.isEmpty());
    }

    @Test
    void testStringElements() {
        LinkedQueue<String> stringQueue = new LinkedQueue<>();
        stringQueue.enqueue("first");
        stringQueue.enqueue("second");
        assertEquals("first", stringQueue.peek());
        assertEquals("first", stringQueue.dequeue());
        assertEquals("second", stringQueue.peek());
        assertEquals("second", stringQueue.dequeue());
        assertTrue(stringQueue.isEmpty());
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

    @Test
    void testEnqueueNullDoesNotChangeQueue() {
        queue.enqueue(10);
        assertThrows(NullPointerException.class, () -> queue.enqueue(null));
        assertEquals(1, queue.size());
        assertEquals(10, queue.peek());
    }
}
