import java.util.*;
import java.io.*;

public class searching {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of array=");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int j=0;j<n;j++){
            arr[j]=sc.nextInt();
        }
        System.out.print("enter the target no.=");
        int tar=sc.nextInt();
        for(int j=0;j<n;j++){
            if(tar==arr[j]){
                System.out.println("element is  present in this array ="+j);

            }
            
            else{
                System.out.println("element is not present at index");
            
            }
        }
    }
    
}
