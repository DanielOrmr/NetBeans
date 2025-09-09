/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classact;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Stack;
/**
 *
 * @author danie
 */
public class Main2 {
    public static void main (String [] args){
        Queue<String> customerQueue = new LinkedList<>();
        Stack<String> resolvedIssues = new Stack<>();
        customerQueue.add("Alice");
        customerQueue.add("Bob");
        customerQueue.add("Charlie");
        customerQueue.add("Diana");
        String[] issues = {
            "Password reset",
            "Account locked",
            "Login failure",
            "Billing error",
        };
      int index = 0;
        while (!customerQueue.isEmpty()) {
            String customer = customerQueue.poll(); 
            String issue = issues[index]; 
            index++;
 
            System.out.println("Serving customer: " + customer);
            System.out.println("Issue resolved: " + issue);
            System.out.println();
 
            resolvedIssues.push(issue);
        }
 
        System.out.println("Resolved Issues (Most Recent First):");
        while (!resolvedIssues.isEmpty()) {
            System.out.println("- " + resolvedIssues.pop());
        }
    }
}
       