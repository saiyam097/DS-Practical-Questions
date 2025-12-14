import java.util.Scanner;
public class SinglyLinkedList{
 static class Node{ int val; Node next; Node(int v){val=v;} }
 Node head;
 public void insertStart(int v){ Node n=new Node(v); n.next=head; head=n; }
 public void insertEnd(int v){ Node n=new Node(v); if(head==null){head=n; return;} Node t=head; while(t.next!=null) t=t.next; t.next=n; }
 public void insertAt(int pos,int v){ if(pos==0){insertStart(v); return;} Node t=head; for(int i=0;i<pos-1 && t!=null;i++) t=t.next; if(t==null) return; Node n=new Node(v); n.next=t.next; t.next=n; }
 public void deleteStart(){ if(head!=null) head=head.next; }
 public void deleteEnd(){ if(head==null) return; if(head.next==null){head=null; return;} Node t=head; while(t.next.next!=null) t=t.next; t.next=null; }
 public void deleteAt(int pos){ if(head==null) return; if(pos==0){head=head.next; return;} Node t=head; for(int i=0;i<pos-1 && t!=null;i++) t=t.next; if(t==null||t.next==null) return; t.next=t.next.next; }
 public int search(int v){ Node t=head; int idx=0; while(t!=null){ if(t.val==v) return idx; t=t.next; idx++; } return -1; }
 public void display(){ Node t=head; if(t==null){ System.out.println("Empty"); return; } while(t!=null){ System.out.print(t.val+" "); t=t.next; } System.out.println(); }
 public static void main(String[]args){
  Scanner s=new Scanner(System.in);
  SinglyLinkedList list=new SinglyLinkedList();
  int q=s.nextInt();
  while(q-- >0){
    int op=s.nextInt();
    if(op==1) list.insertStart(s.nextInt());
    else if(op==2) list.insertEnd(s.nextInt());
    else if(op==3) list.insertAt(s.nextInt(),s.nextInt());
    else if(op==4) list.deleteStart();
    else if(op==5) list.deleteEnd();
    else if(op==6) list.deleteAt(s.nextInt());
    else if(op==7) System.out.println(list.search(s.nextInt()));
    else if(op==8) list.display();
  }
 }
}
