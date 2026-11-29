package org.mahmudkhon.Graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class BasicDfs {
    public static void main(String[] args) {

        Map<String,List<String>>graph=new HashMap<>();

        Map<String,Colors>colors=new HashMap<>();

        Map<String,Integer>discoveryTime=new HashMap<>();

        Map<String,Integer>finishTime=new HashMap<>();

        Map<String,String>parent=new HashMap<>();

        AtomicInteger time =new AtomicInteger(0);

        String[]vertices={"A","B","C","D"};


        for(String i:vertices){
            graph.put(i,new ArrayList<>());
            colors.put(i,Colors.WHITE);
        }
        addEdge("A","C",graph);
        addEdge("A","B",graph);
        addEdge("B","D",graph);
        addEdge("C","D",graph);

        dfs("A",graph,colors,discoveryTime,finishTime,parent,time);

        System.out.println(discoveryTime);

        System.out.println(finishTime);

        System.out.println(parent);

    }

    static void dfs(String vertex,
                    Map<String,List<String>>graph,
                    Map<String,Colors>colors,
                    Map<String,Integer>discoveryTime,
                    Map<String,Integer>finishTime,
                    Map<String,String>parent,
                    AtomicInteger startTime){

        discoveryTime.put(vertex, startTime.addAndGet(1));
        colors.put(vertex,Colors.GREY);

        System.out.println(vertex);


        for(String neighbors:graph.get(vertex)){
            if(colors.get(neighbors).equals(Colors.WHITE)){
                parent.put(neighbors,vertex);
                dfs(neighbors,graph,colors,discoveryTime,finishTime,parent,startTime);
            }
        }
        System.out.println("Marking as black: "+vertex);
        colors.put(vertex,Colors.BLACK);
        finishTime.put(vertex,startTime.addAndGet(1));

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
