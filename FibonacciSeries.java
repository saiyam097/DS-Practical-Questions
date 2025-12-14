import java.util.Scanner;
public class FibonacciSeries{
 public static void fibRecPrint(int limit, int a, int b){
  if(a>limit) return;
  System.out.print(a+" ");
  fibRecPrint(limit,b,a+b);
 }
 public static void main(String[]args){
  Scanner s=new Scanner(System.in);
  int limit=s.nextInt();
  int a=0,b=1;
  while(a<=limit){ System.out.print(a+" "); int t=a+b; a=b; b=t; }
  System.out.println();
  fibRecPrint(limit,0,1);
 }
}
