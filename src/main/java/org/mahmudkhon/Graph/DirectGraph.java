package org.mahmudkhon.Graph;

import java.util.ArrayList;
import java.util.List;

public class DirectGraph {

    public static void main(String[] args) {
        List<List<Integer>>graph=new ArrayList<>();
        for(int i=0;i<6;i++){
            graph.add(new ArrayList<>());
        }

        addEdge(graph,0,1);
        addEdge(graph,0,3);
        addEdge(graph,0,5);
        addEdge(graph,1,5);
        for(int i=0;i<graph.size();i++){
            System.out.println(i+" "+graph.get(i));
        }
    }

    static void addEdge(List<List<Integer>>adj,int u,int v){
        adj.get(u).add(v);
        adj.get(v).add(u);
    }
}
