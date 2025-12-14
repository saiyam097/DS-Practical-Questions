import java.util.Scanner;
public class QuickSort{
 public static void qs(int[]a,int l,int r){
  if(l<r){
    int p=partition(a,l,r);
    qs(a,l,p-1); qs(a,p+1,r);
  }
 }
 public static int partition(int[]a,int l,int r){
  int pivot=a[r]; int i=l-1;
  for(int j=l;j<r;j++) if(a[j]<=pivot){ i++; int t=a[i]; a[i]=a[j]; a[j]=t; }
  int t=a[i+1]; a[i+1]=a[r]; a[r]=t;
  return i+1;
 }
 public static void main(String[]args){
  Scanner s=new Scanner(System.in);
  int n=s.nextInt(); int[]a=new int[n];
  for(int i=0;i<n;i++) a[i]=s.nextInt();
  qs(a,0,n-1);
  for(int x:a) System.out.print(x+" ");
 }
}
