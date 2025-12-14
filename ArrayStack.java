import java.util.Scanner;
public class ArrayStack{
 int[]a; int top=-1;
 public ArrayStack(int n){ a=new int[n]; }
 public void push(int v){ if(top==a.length-1){ System.out.println("Overflow"); return;} a[++top]=v; }
 public void pop(){ if(top==-1){ System.out.println("Underflow"); return;} System.out.println(a[top--]); }
 public void isEmpty(){ System.out.println(top==-1); }
 public void isFull(){ System.out.println(top==a.length-1); }
 public static void main(String[]args){
  Scanner s=new Scanner(System.in);
  ArrayStack st=new ArrayStack(s.nextInt());
  int q=s.nextInt();
  while(q-->0){
    int op=s.nextInt();
    if(op==1) st.push(s.nextInt());
    else if(op==2) st.pop();
    else if(op==3) st.isEmpty();
    else if(op==4) st.isFull();
  }
 }
}
