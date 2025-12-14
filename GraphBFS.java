import java.util.*;
import java.io.*;
public class GraphBFS{
 public static void main(String[]args){
  Scanner s=new Scanner(System.in);
  int n=s.nextInt(), m=s.nextInt();
  List<List<Integer>>g=new ArrayList<>();
  for(int i=0;i<n;i++) g.add(new ArrayList<>());
  for(int i=0;i<m;i++){ int u=s.nextInt(),v=s.nextInt(); g.get(u).add(v); g.get(v).add(u); }
  int start=s.nextInt();
  boolean[]vis=new boolean[n];
  Queue<Integer>q=new LinkedList<>();
  q.add(start); vis[start]=true;
  while(!q.isEmpty()){
    int u=q.poll(); System.out.print(u+" ");
    for(int v:g.get(u)) if(!vis[v]){ vis[v]=true; q.add(v); }
  }
 }
}
