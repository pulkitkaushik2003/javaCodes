import java.util.Arrays;

/** worst casetime complexity=n^2
 * space complexity=O(1)
 * almos sorted time complexity=O(n)
 * stable sort(Relative order is maintained)
 * insertionsort
 */
public class insertionsort {

    public static void Insertionsort( int arr[]){
        for(int i=1;i<arr.length;i++){
            int j=i;
            while(j>0 && arr[j]< arr[j-1]){
                int temp=arr[j];
                arr[j]=arr[j-1];
                arr[j-1]=temp;
                j--;
            }
        }
    }
    public static void main(String[] args) {
        int arr[]={28,48,1,4,2,69,59,94,60};
        Insertionsort(arr);
        System.out.println("sorted array is =");
        System.out.println(Arrays.toString(arr));
    }
}