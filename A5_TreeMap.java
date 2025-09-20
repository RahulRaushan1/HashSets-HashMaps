package A19_Hashmaps;
import java.util.TreeMap;
public class A5_TreeMap {
    public static void main(String[] args) {
        TreeMap<String,Integer> map = new TreeMap<>();
        map.put("Raghav", 76);
        map.put("Himanshu", 83);
        map.put("Amritanshu", 13);
        map.put("Ayushi", 83);
        map.put("Prachi", 88);

        for(String key : map.keySet()){
            System.out.println(key+ " " + map.get(key));
        }

    }
}
