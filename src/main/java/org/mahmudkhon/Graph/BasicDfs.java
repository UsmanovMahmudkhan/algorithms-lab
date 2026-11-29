package org.mahmudkhon.Graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BasicDfs {
    public static void main(String[] args) {
        Map<String,List<String>>graph=new HashMap<>();
        Map<String,Colors>colors=new HashMap<>();

        String[]vertices={"A","B","C","D"};


        for(String i:vertices){
            graph.put(i,new ArrayList<>());
            colors.put(i,Colors.WHITE);
        }
        addEdge("A","C",graph);
        addEdge("A","B",graph);
        addEdge("B","D",graph);
        addEdge("C","D",graph);

        dfs("A",graph,colors);

    }

    static void dfs(String vertex,
                    Map<String,List<String>>graph,
                    Map<String,Colors>colors){
        colors.put(vertex,Colors.GREY);

        System.out.println(vertex);


        for(String neighbors:graph.get(vertex)){
            if(colors.get(neighbors).equals(Colors.WHITE)){
                dfs(neighbors,graph,colors);
            }
        }
        System.out.println("Marking as black: "+vertex);
        colors.put(vertex,Colors.BLACK);
    }



    static void addEdge(String parent, String node, Map<String, List<String>> graph){
        graph.get(parent).add(node);
    }

    enum Colors{
        WHITE,
        GREY,
        BLACK
    }



}
