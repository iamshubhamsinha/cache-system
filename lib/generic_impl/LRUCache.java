package lib.generic_impl;

import java.util.HashMap;
import java.util.Map;

public class LRUCache {

    public static class Node {
        int key;
        int val;
        Node prev;
        Node next;

        public Node(int key, int val) {
            this.key = key;
            this.val = val;
            this.prev = null;
            this.next = null;
        }
    }

    private Map<Integer, Node> cache;
    private final int capacity;
    private Node head;
    private Node tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.cache = new HashMap<>();
        this.head = new Node(0,0);
        this.tail = new Node(0,0);
        this.head.next = tail;
        this.tail.prev = head;
    }
    
    public int get(int key) {
        Node value = cache.get(key);
        if(value != null){
            //removeFromCurrentPost
            removeNode(value);
            //addAtHeadPost
            addAtHead(value);
            return value.val;
        } else 
            return -1;
    }
    
    public void put(int key, int value) {
        if(cache.containsKey(key)){
            Node oldVlaue = cache.get(key);
            oldVlaue.val = value;
            //remove that node
            removeNode(oldVlaue);
            //addAtHeadPost
            addAtHead(oldVlaue);
        } else {
            if(cache.size() == capacity){
                //traverse to get last node <> NP
                Node lru = tail.prev;
                //remove that node
                removeNode(lru);
                //remove that key
                cache.remove(lru.key);
            }
                Node newNode = new Node (key, value);
                //addAtHeadPost
                addAtHead(newNode);
                cache.put(key, newNode);
        }
    }

    public void removeNode(Node del){
        del.prev.next = del.next;
        del.next.prev = del.prev;
    }

    public void addAtHead(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }
}