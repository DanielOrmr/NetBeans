/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classact;
import java.util.Scanner;
import java.util.Arrays;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
/**
 *
 * @author danie
 */
public class arithmeticandArrayException {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter numerator: ");
        int numerator = scanner.nextInt();
        System.out.print("Enter denominator: ");
        int denominator = scanner.nextInt();

        try {
            int result = numerator / denominator;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero!");
        } finally {
            System.out.println("Division operation completed.");
        }
    }
}

//    public static void main(String[] args) {
//        BufferedReader reader = null;
//
//        try {
//            reader = new BufferedReader(new FileReader("example.txt"));
//            String line;
//            
//            while ((line = reader.readLine()) != null) {
//                System.out.println(line);
//            }
//        } catch (IOException e) {
//            System.out.println("IOException occurred: " + e.getMessage());
//        } finally {
//            try {
//                if (reader != null) {
//                    reader.close();
//                }
//            } catch (IOException e) {
//                System.out.println("Error closing reader: " + e.getMessage());
//            }
//            System.out.println("Finally block executed");
//        }
//    }
//}

    
//        Scanner userInput = new Scanner(System.in);
//        int[] numbers = {10, 20, 30};
//        boolean validInput = false;
//       while(!validInput){
//           try {
//            System.out.println("Enter 1st number: ");
//            double num1 = userInput.nextDouble();
//            
//            System.out.println("Enter 2nd number: ");
//            double num2 = userInput.nextDouble();
//            
//            double result = num1 / num2;
//            System.out.println("Result: " + result);
//            System.out.println("Array is: " + Arrays.toString(numbers));
//            
//            validInput = true;
//        } catch (ArithmeticException e){
//            System.out.println("Error cannout divide by 0!");
//        } catch (Exception e){
//            System.out.println("Invalid Input! Please use numbers only.");
//            userInput.nextLine();
//        }
//            
//        }
//        userInput.close();
//
// }
//}