import java.util.Scanner;
public class TowerOfHanoi{
 public static void move(int n,char from,char to,char aux){
  if(n==1){ System.out.println(from+" "+to); return; }
  move(n-1,from,aux,to);
  System.out.println(from+" "+to);
  move(n-1,aux,to,from);
 }
 public static void main(String[]args){
  Scanner s=new Scanner(System.in);
  int n=s.nextInt();
  move(n,'A','C','B');
 }
}
