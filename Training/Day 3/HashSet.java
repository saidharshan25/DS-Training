import java.util.*;
class HashSet {
    public static void main(String []args){
        HashSet<Integer> sets= new HashSet<>();
        sets.add(1);
        sets.add(2);
        sets.add(3);
        System.out.println("Students HashSet: "+sets);
        System.out.println(sets.contains(3));
        sets.remove(1);
        System.out.println("Students HashSet after removing 1: "+sets);
    }
}