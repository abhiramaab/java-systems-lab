package lab.lru;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LRUCacheTest {

    @Test
    void evictsLeastRecentlyUsedItem() {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 10);
        cache.put(2, 20);
        assertEquals(10, cache.get(1)); // 1 becomes MRU, 2 becomes LRU

        cache.put(3, 30);               // evicts key 2
        assertEquals(-1, cache.get(2));
        assertEquals(10, cache.get(1));
        assertEquals(30, cache.get(3));
    }

    @Test
    void updatesExistingKeyAndRefreshesRecency() {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 10);
        cache.put(2, 20);
        cache.put(1, 99);               // updates key 1, makes it MRU
        cache.put(3, 30);               // evicts key 2

        assertEquals(99, cache.get(1));
        assertEquals(-1, cache.get(2));
        assertEquals(30, cache.get(3));
    }

    @Test
    void capacityOneWorksCleanly() {
        LRUCache cache = new LRUCache(1);
        cache.put(1, 100);
        assertEquals(100, cache.get(1));
        cache.put(2, 200);
        assertEquals(-1, cache.get(1));
        assertEquals(200, cache.get(2));
    }
}
