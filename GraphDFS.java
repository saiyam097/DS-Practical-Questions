import java.util.*;
import java.io.*;
public class GraphDFS{
 static void dfs(int u,List<List<Integer>>g,boolean[]vis){
  vis[u]=true; System.out.print(u+" ");
  for(int v:g.get(u)) if(!vis[v]) dfs(v,g,vis);
 }
 public static void main(String[]args){
  Scanner s=new Scanner(System.in);
  int n=s.nextInt(), m=s.nextInt();
  List<List<Integer>>g=new ArrayList<>();
  for(int i=0;i<n;i++) g.add(new ArrayList<>());
  for(int i=0;i<m;i++){ int u=s.nextInt(),v=s.nextInt(); g.get(u).add(v); g.get(v).add(u); }
  int start=s.nextInt();
  boolean[]vis=new boolean[n];
  dfs(start,g,vis);
 }
}
