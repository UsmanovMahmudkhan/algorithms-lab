package org.mahmudkhon.Graph;

import java.util.HashMap;
import java.util.Map;

public class ThreeColors {
    public static void main(String[] args) {
        Map<String,Color>visited=new HashMap<>();
        visited.put("A",Color.WHITE);
        visited.put("B",Color.WHITE);
        visited.put("C",Color.WHITE);
        visited.put("D",Color.WHITE);

        visited.put("A",Color.GRAY);
        visited.put("A",Color.BLACK);

        System.out.println(visited.get("A"));
        System.out.println(visited.get("B"));
    }
}

enum Color{
    WHITE,
    GRAY,
    BLACK
}
