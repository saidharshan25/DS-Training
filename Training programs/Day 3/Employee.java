import java.util.*;
public class Employee{
    public static void main(String [] args){
        int[] attendance={101,105,102,101,107,105,101,102,105,101};
        HashMap <Integer,Integer> map=new HashMap<>();
        for(int i=0;i<attendance.length;i++){
            if(map.containsKey(attendance[i])){
                map.put(attendance[i],map.get(attendance[i])+1);
            }
            else {
                map.put(attendance[i],1);
            }
        }
        for(int key:map.keySet()){
            System.out.println(key+" is present in "+map.get(key)+" Days");
        }
    }
}
