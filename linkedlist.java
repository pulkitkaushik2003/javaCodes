import java.util.*;
import java.io.*;

 class linkedlist {
    Node head;
     class  Node{
        int data;
        Node next;
        Node (int d){
            data=d;
            next=null;
            
        }
    }
    //implementation 
    public  void InsertAtEnd(int newData){
        Node newNode=new Node(newData);
        //if linklist is empty
        if(head==null){
            head=new Node(newData);
            return;
        }
        //if linklist is not empty

        newNode.next=null;
        Node temp=head;
        while (temp.next!=null) {
            temp=temp.next;
        }
        temp.next=newNode;
        return;

    }
    //implementation of display linklist
    public void displayLL(){
        Node current=head;
        while (current!=null) {
            System.out.print(current.data+" ");
            current=current.next;
            
        }
    }
    public static void main(String[] args) {
        
        LinkedHashSet lhset= new LinkedHashSet();
        lhset.add(1);
        lhset.add(2);
        lhset.newHashSet(4);
        System.out.println(lhset);

        
        
    }
    
}