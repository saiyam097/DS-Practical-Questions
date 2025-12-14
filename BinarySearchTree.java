import java.util.Scanner;
public class BinarySearchTree{
 static class Node{ int val; Node left,right; Node(int v){val=v;} }
 Node root;
 public void insert(int v){ root=ins(root,v); }
 private Node ins(Node node,int v){ if(node==null) return new Node(v); if(v<node.val) node.left=ins(node.left,v); else node.right=ins(node.right,v); return node; }
 public boolean search(int v){ Node t=root; while(t!=null){ if(v==t.val) return true; if(v<t.val) t=t.left; else t=t.right; } return false; }
 public void delete(int v){ root=del(root,v); }
 private Node del(Node node,int v){ if(node==null) return null; if(v<node.val) node.left=del(node.left,v); else if(v>node.val) node.right=del(node.right,v); else{
    if(node.left==null) return node.right;
    else if(node.right==null) return node.left;
    Node succ=min(node.right);
    node.val=succ.val;
    node.right=del(node.right,succ.val);
  } return node;
 }
 private Node min(Node n){ while(n.left!=null) n=n.left; return n; }
 public void inorder(){ inorder(root); System.out.println(); }
 private void inorder(Node n){ if(n==null) return; inorder(n.left); System.out.print(n.val+" "); inorder(n.right); }
 public static void main(String[]args){
  Scanner s=new Scanner(System.in);
  BinarySearchTree bst=new BinarySearchTree();
  int q=s.nextInt();
  while(q-->0){
    int op=s.nextInt();
    if(op==1) bst.insert(s.nextInt());
    else if(op==2) System.out.println(bst.search(s.nextInt()));
    else if(op==3) bst.delete(s.nextInt());
    else if(op==4) bst.inorder();
  }
 }
}
