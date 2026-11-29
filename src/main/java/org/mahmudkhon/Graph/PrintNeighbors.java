package org.mahmudkhon.Graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PrintNeighbors {
    public static void main(String[] args) {
        Map<String,List<String>>graph=new HashMap<>();
        String[] vertices={"A","B","C","D"};

        for(int i=0;i<vertices.length;i++){
            graph.put(vertices[i],new ArrayList<>());
        }

        addEdge("A","B",graph);
        addEdge("A","C",graph);
        addEdge("B","D",graph);

        System.out.println(graph);

        printNeighbors("A",graph);


    }

    public static void printNeighbors(String vertex,Map<String,List<String>>graph){
       var lists=graph.get(vertex);
        for(int i=0;i<lists.size();i++){
            System.out.println(vertex+": "+lists.get(i));
        }
    }

    public static void addEdge(String parent, String node, Map<String, List<String>> graph){
        graph.get(parent).add(node);
    }
}
