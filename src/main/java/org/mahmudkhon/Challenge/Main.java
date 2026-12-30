package org.mahmudkhon.Challenge;

import org.mahmudkhon.Challenge.*;

public class Main {
    public static void main(String[] args) {
        Registry<String, Reservation>registry=new Registry<>();
        registry.register("key1",new Reservation("AA1","Test for A","room5"));
        System.out.println(registry.lookUp("key1"));

        Registry<Integer, String> students = new Registry<>();
        students.register(12,"AAA");
        System.out.println(students.lookUp(12));
    }
}
