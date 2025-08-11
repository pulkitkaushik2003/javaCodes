import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class linearprogramming {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array=");
        int n= sc.nextInt();
        int arr[] =new int[n];
        System.out.print("Enter the array element=");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            
        }
        System.out.println("Enter the target ");
        int target=sc.nextInt();


        // create a hashmap key is arr[i], value is i.
        Map <Integer,Integer>map=new HashMap<>();
        for (int i=0;i<n;i++){
            map.put(arr[i],i);

        }


        // if current element is equal to target

        int result[]=new int[2];
        
        for(int i=0;i<n;i++){
            if (arr[i]==target&& map.containsKey(0)){
                result[0]=i;
                result[1]=map.get(0);
                break;

            }
            else if(map.containsKey(target-arr[i])){
                if (map.get(target-arr[i])>i){
                    result[0]=i;
                    result[1]=map.get(target-arr[i]);
                    break;
                }

            }
        }

        System.out.println("two sum of index is["+result[0]+","+result[1]+"]");



        
    }
    
}
