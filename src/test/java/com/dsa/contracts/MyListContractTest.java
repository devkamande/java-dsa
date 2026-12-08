package com.dsa.contracts;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Shared JUnit 5 contract tests for any {@link MyList} implementation.
 * Extend this class in your own test package and implement {@link #createList()}.
 */
public abstract class MyListContractTest {

    private MyList<String> list;

    protected abstract MyList<String> createList();

    @BeforeEach
    void setUp() {
        list = createList();
    }

    @Test
    void newListIsEmpty() {
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void addAndGetElementsInOrder() {
        list.add("A");
        list.add("B");
        list.add("C");

        assertFalse(list.isEmpty());
        assertEquals(3, list.size());
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
        assertEquals("C", list.get(2));
    }

    @Test
    void addAtIndexInsertsAtStartMiddleAndEnd() {
        list.add("B");
        list.add(0, "A");
        list.add(2, "D");
        list.add(2, "C");

        assertEquals(4, list.size());
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
        assertEquals("C", list.get(2));
        assertEquals("D", list.get(3));
    }

    @Test
    void setReplacesAndReturnsOldValue() {
        list.add("old");
        String previous = list.set(0, "new");

        assertEquals("old", previous);
        assertEquals("new", list.get(0));
        assertEquals(1, list.size());
    }

    @Test
    void removeShiftsRemainingElementsAndReturnsRemovedValue() {
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");

        assertEquals("B", list.remove(1));
        assertEquals("A", list.remove(0));
        assertEquals("D", list.remove(1));

        assertEquals(1, list.size());
        assertEquals("C", list.get(0));
    }

    @Test
    void containsChecksPresentAbsentAndNullValues() {
        list.add("alpha");
        list.add(null);

        assertTrue(list.contains("alpha"));
        assertTrue(list.contains(null));
        assertFalse(list.contains("beta"));
        assertNull(list.get(1));
    }

    @Test
    void clearEmptiesList() {
        list.add("X");
        list.add("Y");
        list.clear();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    void supportsAddingManyElements() {
        int count = 100;
        for (int i = 0; i < count; i++) {
            list.add("item-" + i);
        }

        assertEquals(count, list.size());
        assertEquals("item-0", list.get(0));
        assertEquals("item-99", list.get(99));
    }

    @Test
    void throwsIndexOutOfBoundsForInvalidIndices() {
        list.add("only");

        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.set(-1, "x"));
        assertThrows(IndexOutOfBoundsException.class, () -> list.set(1, "x"));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(-1, "x"));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(2, "x"));
    }
}
