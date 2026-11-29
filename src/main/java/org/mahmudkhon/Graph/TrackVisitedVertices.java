package org.mahmudkhon.Graph;

import java.util.HashMap;
import java.util.Map;

public class TrackVisitedVertices {
    public static void main(String[] args) {
        Map<String,Boolean>visited=new HashMap<>();
        visited.put("A",false);
        visited.put("B",false);
        visited.put("C",false);
        visited.put("D",false);


        visited.put("A",true);

        System.out.println(visited.get("A"));
        System.out.println(visited.get("B"));
    }
}
