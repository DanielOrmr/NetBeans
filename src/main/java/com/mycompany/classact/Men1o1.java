/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classact;
import java.util.SortedMap;
import java.util.TreeMap;
/**
 *
 * @author danie
 */
public class Men1o1 {
    public static void main(String[] args){
        SortedMap<String, Integer> s = new TreeMap<>();
        
        s.put("A", 1);
        s.put("C", 3);
        s.put("B", 2);
        
        System.out.println("SortedMap: " + s);
        
        int ans = s.get("A");
        System.out.println("Value of A: " + ans);
        s.remove("B");
        
        System.out.println("Updated SortedMap After removal: " + s);
        
    }
}
