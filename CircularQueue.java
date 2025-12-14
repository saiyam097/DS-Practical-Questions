import java.util.Scanner;
public class CircularQueue{
 int[]a; int front=0,rear=0,size=0;
 public CircularQueue(int n){ a=new int[n]; }
 public void push(int v){ if(size==a.length){ System.out.println("Overflow"); return;} a[rear]=v; rear=(rear+1)%a.length; size++; }
 public void pop(){ if(size==0){ System.out.println("Underflow"); return;} System.out.println(a[front]); front=(front+1)%a.length; size--; }
 public void isEmpty(){ System.out.println(size==0); }
 public void isFull(){ System.out.println(size==a.length); }
 public static void main(String[]args){
  Scanner s=new Scanner(System.in);
  CircularQueue q=new CircularQueue(s.nextInt());
  int ops=s.nextInt();
  while(ops-->0){
    int op=s.nextInt();
    if(op==1) q.push(s.nextInt());
    else if(op==2) q.pop();
    else if(op==3) q.isEmpty();
    else if(op==4) q.isFull();
  }
 }
}
