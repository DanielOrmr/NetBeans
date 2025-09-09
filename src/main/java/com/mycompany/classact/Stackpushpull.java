/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classact;
import java.util.Stack;
/**
 *
 * @author danie
 */
public class Stackpushpull {
    public static void main(String[] args){
        Stack<String> stack = new Stack<>();
        
        stack.push("Grapes");
        stack.push("Raspberries");
        stack.push("Coconuts");
        stack.push("Dragon Fruit");
        
        System.out.println("Your stack is: " + stack);
        System.out.println("Your peaked stack item is: " + stack.peek());
       
        
    }
    
    
}
