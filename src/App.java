import lib.generic_impl.LFUCache;
import lib.generic_impl.LRUCache;

public class App {
    public static void main(String[] args) throws Exception {

        LFUCache cache = new LFUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        System.out.println(cache.get(1));       // returns 1
        cache.put(3, 3);    // evicts key 2
        System.out.println(cache.get(2));       // returns -1 (not found)
        System.out.println(cache.get(3));       // returns 3


        LRUCache obj = new LRUCache(2);
        obj.put(1, 1);
        obj.put(2, 2);
        System.out.println(obj.get(1));       // returns 1
        obj.put(3, 3);    // evicts key 2
        System.out.println(obj.get(2));       // returns -1 (not found)
        System.out.println(obj.get(3));       // returns 3
        
    }
}
