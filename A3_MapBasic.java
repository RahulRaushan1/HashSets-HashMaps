package A19_Hashmaps;
import java.util.HashMap;
public class A3_MapBasic {
    public static void main(String[] args) {
        HashMap <String,Integer> map = new HashMap<>();
        map.put("Raghav",76);
        map.put("Himanshu", 83);
        map.put("Amritanshu", 82);
        map.put("Ayushi", 88);
        map.put("Prachi",13);
        System.out.println(map);
        System.out.println(map.containsKey("Prachi"));
        System.out.println(map.containsValue(13));
    }
}
