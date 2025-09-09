/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classact;
import java.util.*;
/**
 *
 * @author danie
 */
public class Joseph {
    public static void main(String[] args){
        Map<String, Integer> hm = new HashMap<String, Integer>();
        hm.put("a", 100);
        hm.put("b", 200);
        hm.put("c", 300);
        hm.put("d", 400);
        
        for(Map.Entry<String, Integer> me : hm.entrySet()){
        System.out.print(me.getKey() + ":");
        System.out.print(me.getValue() + ":");
        
    }
                
    }
}
