import java.util.*;
public class Main{
    public static void main(String []args){
        HashMap<Integer,String> map = new HashMap<>();
        map.put(1,"Alice");
        map.put(2,"Bob");
        System.out.println(map);
        System.out.println(map.get(2));
        System.out.println(map.containsKey(1));
        map.remove(1);
        System.out.print(map);
    }
}
