import java.util.*;
public class Hashing {
    public static void main(String [] arsg){
        HashMap<Integer,String> students = new HashMap<>();
        students.put(1,"Sai");
        students.put(2,"Dharshan");
        students.put(3,"Ramesh");
        System.out.println("Students HashMap: "+students);
        System.out.println("Size of HashMap: "+students.size());
        students.remove(2);
        System.out.println("Students HashMap after removing key 2: "+students);
        System.out.println("Size of HashMap after removing key 2: "+students.size()); 
    }
}