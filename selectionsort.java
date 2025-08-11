import java.util.Arrays;

public class selectionsort {
    public static void Selectionsort(int arr[]){
        for(int i=0;i<arr.length;i++) {
        int mid_idx=i;
          for(int j=i+1;j<arr.length;j++)
          {
            if(arr[j]<arr[mid_idx]){
                mid_idx=j;
            }
           }
           if(mid_idx!=i){
            int temp=arr[mid_idx];
            arr[mid_idx]=arr[i];
            arr[i]=temp;
           }

        }
    }
    public static void main(String[] args) {
        int arr[]={28,48,9,4,2,69,59,94,60};
        Selectionsort(arr);
        System.out.println("sorted array is =");
        System.out.println(Arrays.toString(arr));
    }
    
}
