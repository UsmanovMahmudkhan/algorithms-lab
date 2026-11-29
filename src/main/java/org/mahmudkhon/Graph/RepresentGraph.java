package org.mahmudkhon.Graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RepresentGraph {
    public static void main(String[] args) {
        /**
         * A → B
         * A → C
         * B → D
         * C → D
         */

        Map<String ,List<String>>graph=new HashMap<>();

        String[] vertices={"A","B","C","D"};
        for(int i=0;i< vertices.length;i++)
        {
            graph.put(vertices[i],new ArrayList<>());
        }
        addNode("A","B",graph);
        addNode("A","C",graph);
        addNode("B","D",graph);
        addNode("C","D",graph);

        System.out.println(graph);

    }

    public static void addNode(String parent,String nodeValue, Map<String, List<String >>graph){
        graph.get(parent).add(nodeValue);
       // graph.get(nodeValue).add(parent);
    }
}
