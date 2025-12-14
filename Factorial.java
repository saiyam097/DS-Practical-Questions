import java.util.Scanner;
public class Factorial{
 public static long factRec(int n){ if(n<=1) return 1; return n*factRec(n-1); }
 public static long factIter(int n){ long r=1; for(int i=2;i<=n;i++) r*=i; return r; }
 public static void main(String[]args){
  Scanner s=new Scanner(System.in);
  int n=s.nextInt();
  System.out.println(factIter(n));
  System.out.println(factRec(n));
 }
}
