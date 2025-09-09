/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classact;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.Map;
import java.util.HashMap;
/**
 *
 * @author danie
 */
public class Maps {
    public static void main(String[] args){
        SortedMap<String, Integer> s = new TreeMap<>();
        
        s.put("A", 1);
        s.put("C", 3);
        s.put("B", 2);
        
        
        System.out.println("Map size: " + s.size());
        
        Map<String, Integer> map2 = new HashMap<>();
        
        map2.putAll(s);
        System.out.println("Copied map: " + map2);
        
        if (s.isEmpty()){
            System.out.println("Map is empty");
        } else 
            System.out.println("Map has values");

    }
}
