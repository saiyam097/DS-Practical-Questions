import java.util.Scanner;
public class CircularLinkedList{
 static class Node{ int val; Node next; Node(int v){val=v;} }
 Node tail;
 public void insertEnd(int v){ Node n=new Node(v); if(tail==null){ tail=n; tail.next=tail; return;} n.next=tail.next; tail.next=n; tail=n; }
 public void display(){
  if(tail==null){ System.out.println("Empty"); return; }
  Node t=tail.next;
  do{ System.out.print(t.val+" "); t=t.next; }while(t!=tail.next);
  System.out.println();
 }
 public static void main(String[]args){
  Scanner s=new Scanner(System.in);
  CircularLinkedList c=new CircularLinkedList();
  int n=s.nextInt();
  for(int i=0;i<n;i++) c.insertEnd(s.nextInt());
  c.display();
 }
}
