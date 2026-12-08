package com.dsa.contracts;

/**
 * Starter contract for list data structures (e.g., Dynamic Array, Linked List).
 *
 * @param <T> element type
 */
public interface MyList<T> {

    /** Appends the element to the end of the list. */
    void add(T element);

    /** Inserts the element at the given index (0 <= index <= size()). */
    void add(int index, T element);

    /** Returns the element at the given index (0 <= index < size()). */
    T get(int index);

    /** Replaces the element at the given index and returns the previous value. */
    T set(int index, T element);

    /** Removes and returns the element at the given index (0 <= index < size()). */
    T remove(int index);

    /** Returns the number of elements in the list. */
    int size();

    /** Returns true if the list contains no elements. */
    boolean isEmpty();

    /** Returns true if the list contains an element equal to the given value. */
    boolean contains(T element);

    /** Removes all elements from the list. */
    void clear();
}
