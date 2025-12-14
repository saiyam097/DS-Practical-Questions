import java.util.Scanner;
public class InsertDeleteArray{
 public static void main(String[]args){
  Scanner s=new Scanner(System.in);
  int n=s.nextInt();
  int[]a=new int[n+1];
  for(int i=0;i<n;i++) a[i]=s.nextInt();
  int choice=s.nextInt();
  if(choice==1){
    int pos=s.nextInt();
    int val=s.nextInt();
    if(pos<0||pos>n){ System.out.println("Invalid position"); return;}
    for(int i=n;i>pos;i--) a[i]=a[i-1];
    a[pos]=val;
    for(int i=0;i<=n;i++) System.out.print(a[i]+" ");
  }else if(choice==2){
    int pos=s.nextInt();
    if(pos<0||pos>=n){ System.out.println("Invalid position"); return;}
    for(int i=pos;i<n-1;i++) a[i]=a[i+1];
    for(int i=0;i<n-1;i++) System.out.print(a[i]+" ");
  }else System.out.println("Invalid choice");
 }
}
