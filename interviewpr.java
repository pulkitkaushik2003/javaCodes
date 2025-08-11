import java.util.Scanner;

public class interviewpr {
    public static int binarysearch(int arr[],int tar){
        int low =0; int high=arr.length-1;
        int res=-1;
        while (low<=high) {
            int mid =low +(high-low)/2;
            if (tar==arr[mid]){
                res=mid;
               high=mid-1;
                
            }
            else if(tar<arr[mid]){
                high =mid-1;


            }
            else{
                low=mid+1;
            }
            
        }return res;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of the array=");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for (int i=0;i<n;i++){
            arr[i]=sc.nextInt();

        }
        System.out.println("enter the target element=");
        int tar=sc.nextInt();
        int res=binarysearch(arr,tar);
        if (res==0){
            System.out.println("array is not found");

        }
        else{
            System.out.println("search element is found at location="+res);
        }

        
    }
    
}
