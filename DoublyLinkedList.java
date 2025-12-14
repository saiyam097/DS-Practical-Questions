import java.util.Scanner;
public class DoublyLinkedList{
 static class Node{ int val; Node prev,next; Node(int v){val=v;} }
 Node head,tail;
 public void insertEnd(int v){ Node n=new Node(v); if(head==null){head=tail=n; return;} tail.next=n; n.prev=tail; tail=n; }
 public void display(){ Node t=head; if(t==null){ System.out.println("Empty"); return; } while(t!=null){ System.out.print(t.val+" "); t=t.next; } System.out.println(); }
 public static void main(String[]args){
  Scanner s=new Scanner(System.in);
  DoublyLinkedList d=new DoublyLinkedList();
  int n=s.nextInt();
  for(int i=0;i<n;i++) d.insertEnd(s.nextInt());
  d.display();
 }
}
