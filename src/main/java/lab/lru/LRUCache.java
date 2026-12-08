package lab.lru;

import java.util.HashMap;
import java.util.Map;

/**
 * Day 1: In-Memory LRU Cache (O(1) get and put).
 *
 * Rules:
 * - Do NOT use LinkedHashMap. Build it from scratch with HashMap + Doubly Linked List.
 * - Head = Most Recently Used (MRU), Tail = Least Recently Used (LRU).
 * - Use dummy head and dummy tail sentinel nodes to avoid null checks.
 */
public class LRUCache {

    private static class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> map;
    private final Node head; // dummy MRU boundary
    private final Node tail; // dummy LRU boundary

    public LRUCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.head = new Node(-1, -1);
        this.tail = new Node(-1, -1);
        // TODO 1: Connect head <-> tail

        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        // TODO 2:
        // 1. If key not in map, return -1
        // 2. Otherwise, move node to front (MRU) and return its value
        Node node = map.get(key);
        if (node == null){
            return -1;
        }
        remove(node);
        insertAtFront(node);
        return node.value;
    }

    public void put(int key, int value) {
        // TODO 3:
        // 1. If key exists: update value, move node to front (MRU)
        // 2. If key is new:
        //    a) If map.size() == capacity: evict LRU node (tail.prev) from list & map
        //    b) Create new node, insert at front (MRU), put in map
        if (map.containsKey(key)) {
            Node existing = map.get(key);
            existing.value = value;
            remove(existing);
            insertAtFront(existing);
            return;
        }

        if (map.size() == capacity){
            Node lru = tail.prev;
            remove(lru);
            map.remove(lru.key);
        }

        Node newNode = new Node(key, value);
        insertAtFront(newNode);
        map.put(key, newNode);
    }

    private void remove(Node node) {
        // TODO 4: Unlink node from its prev and next neighbors
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insertAtFront(Node node) {
        // TODO 5: Insert node right after dummy head (head <-> node <-> oldFirst)
        Node oldFirst = head.next;
        node.next = oldFirst;
        node.prev = head;
        head.next = node;
        oldFirst.prev = node;
    }
}
