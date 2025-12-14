import java.util.Scanner;
import java.util.StringTokenizer;
public class BinaryTreeTraversal{
 static class Node{ int val; Node left,right; Node(int v){val=v;} }
 static Node build(Integer[]arr,int i){
  if(i>=arr.length||arr[i]==null) return null;
  Node n=new Node(arr[i]);
  n.left=build(arr,2*i+1);
  n.right=build(arr,2*i+2);
  return n;
 }
 static void inorder(Node n){ if(n==null) return; inorder(n.left); System.out.print(n.val+" "); inorder(n.right); }
 static void preorder(Node n){ if(n==null) return; System.out.print(n.val+" "); preorder(n.left); preorder(n.right); }
 static void postorder(Node n){ if(n==null) return; postorder(n.left); postorder(n.right); System.out.print(n.val+" "); }
 public static void main(String[]args){
  Scanner s=new Scanner(System.in);
  int n=s.nextInt();
  Integer[]arr=new Integer[n];
  for(int i=0;i<n;i++){ String t=s.next(); if(t.equals("n")) arr[i]=null; else arr[i]=Integer.parseInt(t); }
  Node root=build(arr,0);
  inorder(root); System.out.println();
  preorder(root); System.out.println();
  postorder(root); System.out.println();
 }
}
