package queue;

import java.util.NoSuchElementException;

/**
 * A generic linked implementation of the Queue ADT.
 * 
 * @param <T> the type of elements in the queue
 */
public class LinkedQueue<T> {
    
    /** Node class for the linked list implementation. */
    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> front;
    private Node<T> rear;
    private int size;

    /**
     * Constructs an empty queue.
     */
    public LinkedQueue() {
        front = rear = null;
        size = 0;
    }

    /**
     * Adds an element to the rear of the queue.
     * 
     * @param item the element to add
     * @throws NullPointerException if the item is null
     */
    public void enqueue(T item) {
        // TODO: Implement this method
    }

    /**
     * Removes and returns the element from the front of the queue.
     * 
     * @return the element removed from the front
     * @throws NoSuchElementException if the queue is empty
     */
    public T dequeue() {
        // TODO: Implement this method
        return null;
    }

    /**
     * Returns the element at the front of the queue without removing it.
     * 
     * @return the front element
     * @throws NoSuchElementException if the queue is empty
     */
    public T peek() {
        // TODO: Implement this method
        return null;
    }

    /**
     * Checks if the queue is empty.
     * 
     * @return true if the queue is empty, false otherwise
     */
    public boolean isEmpty() {
        // TODO: Implement this method
        return false;
    }

    /**
     * Returns the number of elements in the queue.
     * 
     * @return the size of the queue
     */
    public int size() {
        // TODO: Implement this method
        return 0;
    }
}