import java.util.HashMap;
import java.util.Map;

public class hashfunction {
    public static void main(String[] args) {
        HashMap<Integer,String>hashMap=new HashMap<>();
        hashMap.put(1, "Priya");
        hashMap.put(2, "ashish");
        hashMap.put(3, "Pulkit");
        hashMap.put(4, "ankit");
        hashMap.put(5, "atul");
        System.out.println("hashmap of the givendata"+hashMap);

        //funcanality of get function
        String result=hashMap.get(4);
        System.out.println("value of hashmap key="+result);
        for(Map.Entry<Integer,String>e:hashMap.entrySet()){
            System.out.println("hashamp is :"+e.getKey()+":"+e.getValue());
        }
    }
    
}
