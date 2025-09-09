/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classact;

/**
 *
 * @author danie
 */
public class IncreasedProduction {
    public static void main(String[] args){
    double partsAVG = 4000;
    
    for (int month = 1; month <= 24; month++){
        System.out.printf("Parts made: %d: %.2f%n", month, partsAVG);
                partsAVG += partsAVG*0.06;
}
    }
}    