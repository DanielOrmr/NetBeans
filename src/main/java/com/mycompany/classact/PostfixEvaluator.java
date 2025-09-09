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
public class PostfixEvaluator {
    public static int evaluatePostfix(String expression) {
        Stack<Integer> stack = new Stack<>();
        String[] tokens = expression.split(" ");

        for (String token : tokens) {
            if (token.matches("\\d+")) { 
                stack.push(Integer.parseInt(token));
            } else { 
                int b = stack.pop();
                int a = stack.pop();
                switch (token) {
                    case "+":
                        stack.push(a + b);
                        break;
                    case "-":
                        stack.push(a - b);
                        break;
                    case "*":
                        stack.push(a * b);
                        break;
                    case "/":
                        stack.push(a / b); 
                        break;
                }
            }
        }
        return stack.pop(); 
    }

    public static void main(String[] args) {
        String expression = "5 3 + 8 2 - *";
        int result = evaluatePostfix(expression);
        System.out.println("Result: " + result);
    }
}


