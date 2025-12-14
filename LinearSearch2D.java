import java.util.Scanner;
public class LinearSearch2D{
 public static void main(String[]args){
  Scanner s=new Scanner(System.in);
  int r=s.nextInt(),c=s.nextInt();
  int[][]m=new int[r][c];
  for(int i=0;i<r;i++) for(int j=0;j<c;j++) m[i][j]=s.nextInt();
  int x=s.nextInt();
  boolean found=false;
  for(int i=0;i<r;i++) for(int j=0;j<c;j++) if(m[i][j]==x){ System.out.println(i+" "+j); found=true; return; }
  if(!found) System.out.println("-1 -1");
 }
}
