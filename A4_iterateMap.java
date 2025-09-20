package A19_Hashmaps;
import java.util.HashMap;
public class A4_iterateMap {
    public static void main(String[] args) {
        HashMap<String,Integer> map = new HashMap<>();
        map.put("Raghav", 76);
        map.put("Himanshu", 83);
        map.put("Amritanshu", 13);
        map.put("Ayushi", 83);
        map.put("Prachi", 88);

        for( String key : map.keySet()){
            int val = map.get(key);
            System.out.println(key + " " + val);
        }
        System.out.println();
        for (int val : map.values()){
            System.out.println(val);
        }
        System.out.println();
        for(Object pair : map.entrySet()){
            System.out.println(pair);
        }

    }
}
