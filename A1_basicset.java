package A19_Hashmaps;
import java.util.HashSet;
public class A1_basicset {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        // Insert : TC = O(1)
        set.add(10);
        set.add(100);
        set.add(20);
        set.add(-8);
        System.out.println(set+" " + set.size());
        //  search - true/false  : TC = O(1)
        System.out.println(set.contains(50));
        set.add(50);
        System.out.println(set.contains(50));
        set.remove(100);
        System.out.println(set +" " + set.size());
        Object[] arr = set.toArray();
        for(int i = 0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

    }
}
