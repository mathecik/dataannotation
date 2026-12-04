package org.bst;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class OrderIndexTest {

    @Test
    void insertAndLookup() {
        OrderIndex index = new OrderIndex();
        for (int id : new int[] {17, 5, 23, 2, 11}) {
            index.insert(id);
        }
        assertTrue(index.contains(11));
        assertFalse(index.contains(4));
        assertEquals(List.of(2, 5, 11, 17, 23), index.inOrderKeys());
        assertEquals(5, index.size());
        assertEquals(3, index.height());
    }

    @Test
    void duplicatesAreIgnored() {
        OrderIndex index = new OrderIndex();
        index.insert(7);
        index.insert(7);
        assertEquals(1, index.size());
    }
    @Test
    void kthOrderUsesSubtreeSizes() {
        OrderIndex index = new OrderIndex();
        for (int id : new int[] {17, 5, 23, 2, 11}) {
            index.insert(id);
        }
        assertEquals(5, index.root().size);
        assertEquals(2, index.kthOrder(1));
        assertEquals(11, index.kthOrder(3));
        assertEquals(23, index.kthOrder(5));
        assertThrows(IllegalArgumentException.class, () -> index.kthOrder(0));
        assertThrows(IllegalArgumentException.class, () -> index.kthOrder(6));
    }
}
