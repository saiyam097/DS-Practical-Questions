import java.util.Scanner;
public class MatrixAddMul{
 public static void main(String[]args){
  Scanner s=new Scanner(System.in);
  int r=s.nextInt(), c=s.nextInt();
  int[][]A=new int[r][c],B=new int[r][c];
  for(int i=0;i<r;i++) for(int j=0;j<c;j++) A[i][j]=s.nextInt();
  for(int i=0;i<r;i++) for(int j=0;j<c;j++) B[i][j]=s.nextInt();
  int[][]add=new int[r][c];
  for(int i=0;i<r;i++){ for(int j=0;j<c;j++){ add[i][j]=A[i][j]+B[i][j]; System.out.print(add[i][j]+" "); } System.out.println(); }
  int p=s.nextInt();
  int[][]C=new int[r][p];
  int[][]B2=new int[c][p];
  for(int i=0;i<c;i++) for(int j=0;j<p;j++) B2[i][j]=s.nextInt();
  for(int i=0;i<r;i++) for(int j=0;j<p;j++){
    int sum=0;
    for(int k=0;k<c;k++) sum+=A[i][k]*B2[k][j];
    C[i][j]=sum;
  }
  for(int i=0;i<r;i++){ for(int j=0;j<p;j++) System.out.print(C[i][j]+" "); System.out.println(); }
 }
}
