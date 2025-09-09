/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classact;
import java.util.Scanner;

/**
 *
 * @author danie
 */
public class BarChart {
    public static void main(String[] args){
        Scanner userInput = new Scanner(System.in);
        int[] scores = new int[5];
    for( int i = 0; i<scores.length;i++){
        System.out.print("Enter score: ");
        scores[i] = userInput.nextInt();
    }
    System.out.print("\nScore table: ");
//    System.out.print("Input\tStars ");
    System.out.print("Sudent scores in *\n");
    
    for (int i = 0; i < scores.length; i++) {
            System.out.print(scores[i] + "\t");

            
            for (int j = 0; j < scores[i]; j++) {
                System.out.print("*");
            }
            System.out.println(); 
        }

        userInput.close();
}}
 