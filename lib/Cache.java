package lib;

public interface Cache {

    public int size();

    public void put(String key, String value);

    public String get(String key);

    public void remove(String key);

    public void clear();
    
}
