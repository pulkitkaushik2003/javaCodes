import java.util.Scanner;
import java.io.*;

public class sqrareroot {
    public static int perfectsquare(int num){
    int low=0,high=num,res=-1;
    while(low<=high){
        int mid=low +(high-low)/2;
        int val=mid*mid;
        if(val==num){
            return mid;

        }
        else if(val<num){
            res=mid;
            low=mid+1;
        }
        else{
            high=mid-1;
        }
    }return res;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the no.=");
        int num=sc.nextInt();
        int res=perfectsquare(num);
        System.out.println("Enter numbers squareroot is=" +res);
    }
    
}
