package org.mahmudkhon.Challenge;

import java.util.HashMap;

public class Registry<K,V> {
    private final HashMap<K,V>map=new HashMap<>();


    //register
    public void register(K key,V value){
        if(map.containsKey(key)){
            throw new RegistryException("Already Registered");
        }
        map.put(key,value);
    }

    //cancel
    public boolean cancel(K key){
        return (boolean) map.remove(key);
    }

    //lookup
    public V lookUp(K key){
        if(map.containsKey(key)){
            V object=map.get(key);
            return object;
        }
        return null;
    }

    //size

    public int size(){
        return map.size();
    }
}
