import java.util.LinkedHashMap;

public class LinkedHashMapDemo {
    public static void main(String[] args) {

        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        map.put(3, "Java");
        map.put(1, "Python");
        map.put(2, "C++");
        map.put(null, "NullKey");
        map.put(4, null);

        System.out.println("LinkedHashMap elements:");
        System.out.println(map);
    }
}
