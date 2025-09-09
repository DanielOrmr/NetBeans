/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classact;

/**
 *
 * @author danie
 */
public class Population {
    public static void main(String[] args){
    double Mauritius = 1_300_000;
    double SouthAfrica = 63_210_000;
    int years = 0;
    
    while(Mauritius < SouthAfrica){
        Mauritius += Mauritius * 0.0101;
        SouthAfrica -= SouthAfrica * 0.0015;
        years++;
    }
    System.out.printf("It took %d years for populations to be equal or for Mauritius to surpass South Africa ", years);
    System.out.println("Final pop: "+ "Mauritius: "+Mauritius + " South Africa: " + SouthAfrica);
    }
}
