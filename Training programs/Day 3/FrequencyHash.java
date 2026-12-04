import java.util.*;
public class FrequencyHash {
    public static void main(String []args){
        int [] arr={1,1,2,3,1,2,3};
        HashMap <Integer,Integer> map = new HashMap<>();
        for (int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }
            else{
                map.put(arr[i],1);
            }
        } 
        for(int key:map.keySet()){
            System.out.println(key+"->"+map.get(key));  
        }
    }
}