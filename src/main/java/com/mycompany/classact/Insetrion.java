/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classact;
import java.util.Collections;
import java.util.Scanner;
import java.util.Arrays;
/**
 *
 * @author danie
 */
public class Insetrion{
    public static void main(String[] args) {
        String[] booksinStock = {"Avatar: The Last Airbender", "1984", "The Alchemist", "The Hobbit"};

        
        for (int i = 1; i < booksinStock.length; i++) {
            String key = booksinStock[i];
            int j = i - 1;

            
            while (j >= 0 && booksinStock[j].compareTo(key) > 0) {
                booksinStock[j + 1] = booksinStock[j];
                j--;
            }
            booksinStock[j + 1] = key;
        }

        
        System.out.println("Books in stock (sorted):");
        for (int i = 0; i < booksinStock.length; i++) {
            System.out.println((i + 1) + ". " + booksinStock[i]);
        }

       
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number between 1-4: ");
        int choice = scanner.nextInt();

        if (choice >= 1 && choice <= booksinStock.length) {
            System.out.println("Book found at position: " + choice);
            System.out.println("Book name: " + booksinStock[choice - 1]);
        } else {
            System.out.println("Invalid number! Please enter a number between 1 and 4.");
        }
    }
}


