package org.mahmudkhon.Graph;

public class Recursion {
    public static void main(String[] args) {
        countdown(10);
    }

    static void countdown(int n){
        if(n>=0){
            System.out.println(n);
            countdown(n-1);
        }
    }
}
