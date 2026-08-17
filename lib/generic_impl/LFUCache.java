package lib.generic_impl;

import java.util.HashMap;
import java.util.Map;

public class LFUCache {

    public static class Node {

        public int key;

        public int value;

        public int freq;

        public Node next;

        public Node prev;

        public Node(int key, int value) {
            this.key = key;
            this.value = value;
            this.freq = 1;
            this.next = null;
            this.prev = null;
        }
    }

    public static class DoublyLinkedList {

        public Node head;

        public Node tail;

        public int size;

        public DoublyLinkedList() {
            this.head = new Node(0,0);
            this.tail = new Node(0,0);
            head.next = tail;
            tail.prev = head;
            this.size = 0;
        }

        public void addNode(Node node) {
            node.next = head.next;
            node.prev = head;
            head.next.prev = node;
            head.next = node;
            size++;
        }

        public void removeNode(Node node) {
            node.next.prev = node.prev;
            node.prev.next = node.next;
            size--;
        }

        public Node removeTail() {
            if(size == 0)
                return null;
            Node lru = tail.prev;
            removeNode(lru);
            return lru;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> cache;
    private final Map<Integer, DoublyLinkedList> freqMap;
    private int minFreq;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.cache = new HashMap<>();
        this.freqMap = new HashMap<>();
        this.minFreq = 0;
    }
    
    public int get(int key) {
        Node node = cache.get(key);
        if(node == null){
            return -1;
        } else {
            updateFrequency(node);
            return node.value;
        }
    }
    
    public void put(int key, int value) {
        if(capacity <= 0)
            return;
        if(cache.containsKey(key)) {
            Node node = cache.get(key);
            node.value = value;
            updateFrequency(node);
        } else {
            if(cache.size() >= capacity) {
                DoublyLinkedList minFreqList = freqMap.get(minFreq);
                Node removed = minFreqList.removeTail();
                if(removed != null){
                    cache.remove(removed.key);
                }
            }
            Node newNode = new Node(key, value);
            minFreq = 1;
            freqMap.computeIfAbsent(1,k -> new DoublyLinkedList()).addNode(newNode);
            cache.put(key, newNode);
        }
    }

    private void updateFrequency(Node node) {
        int oldFreq = node.freq;
        DoublyLinkedList oldNodeList = freqMap.get(oldFreq);
        oldNodeList.removeNode(node);
        if(oldFreq == minFreq && oldNodeList.size == 0)
            minFreq++;
        node.freq++;
        freqMap.computeIfAbsent(node.freq,k -> new DoublyLinkedList()).addNode(node);
    }
}
