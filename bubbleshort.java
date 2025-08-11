import java.lang.reflect.Array;
import java.util.Arrays;
/**
 * worst casetime complexity=n^2
 * space complexity=O(1)
 * unstable sort
 * Innerbubbleshort
 */


public class bubbleshort {
    public static void Bubbleshort( int arr[]){
        for(int i=0;i<arr.length;i++){
            boolean swapped=false;
            for(int j=0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    swapped=true;
                }
            }
            if(!swapped){
                break;
            }
        }
    }
    public static void main(String[] args) {
        int arr[]={20,10,6,86,98,89,57,97,78};
        Bubbleshort(arr);
        System.out.println("sorted array is ");
        System.out.println(Arrays.toString(arr));

    }
    
}
