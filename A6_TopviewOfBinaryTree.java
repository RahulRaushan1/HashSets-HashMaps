package A19_Hashmaps;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
public class A6_TopviewOfBinaryTree {
    public static class Pair{
        Node node ;
        int level;
        Pair (Node node , int level){
            this.node= node ;
            this.level = level;
        }
    }
    static class Node {
        Node left;
        Node right;
        int data;

        Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }
    public static void topView(Node root) {
        HashMap<Integer,Integer> map = new HashMap<>();
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root,0));
        int minLevel = Integer.MAX_VALUE;
        int maxLevel = Integer.MIN_VALUE;
        while(q.size()>0){
            Pair temp = q.remove();
            Node n = temp.node;
            int lvl = temp.level;
            minLevel= Math.min(minLevel,lvl);
            maxLevel= Math.max(maxLevel,lvl);
            if(!map.containsKey(lvl))
                map.put(lvl,n.data);
            if(n.left!=null) q.add(new Pair(n.left,lvl-1));
            if(n.right!=null) q.add(new Pair(n.right,lvl+1));
        }
        for (int i = minLevel;i<maxLevel;i++){
            System.out.print(map.get(i)+ " ");
        }


    }
    public static void main(String[] args) {
        // Build a sample tree
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        root.left.left.left = new Node(8);

        // Run topView
        System.out.print("Top View of the Binary Tree:");
        topView(root);
    }
}
