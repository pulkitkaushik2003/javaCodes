import java.util.HashMap;
import java.util.Scanner;

public class pwNonrepeatingpr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string");
        String str=sc.nextLine();
        HashMap <Character,Integer>map=new HashMap<>();
        //constrution of hashmap
        //key -unique character in the String
        //value -frequency of character in the string

        for(int i=0;i<str.length();i++){
            if(map.containsKey(str.charAt(i))){
                map.put(str.charAt(i), map.get(str.charAt(i))+1);
            }
            else{
                map.put(str.charAt(i), 1);
            }
        }
        int result=-1;
        for(int i=0;i<str.length();i++){
            if(map.get(str.charAt(i))==1){
                System.out.print("The first non repating character is =" + i);
                result=1;
                break;

            }
        }
        if (result==-1){
            System.out.println("No non repeating character is present in the string");
        }
    }
    
}
