package A19_Hashmaps;
import java.util.HashSet;
public class A2_SetIterate {
    public static void main(String[] args) {
        int [] arr = { 4,9,2,6,4,8,1};
        for(int ele : arr){
            System.out.print(ele+ " ");
        }
        System.out.println();
        HashSet<Integer> set = new HashSet<>();
        set.add(10);
        set.add(100);
        set.add(20);
        set.add(-8);
        for(int ele : set){
            System.out.println(ele+" ");
        }

    }
}
