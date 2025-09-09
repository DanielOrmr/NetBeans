package com.mycompany.classact;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author danie
 */


public class PetListManager {
    public static void main(String[] args) {
        // 1. Create an ArrayList<String> called petList
        ArrayList<String> petList = new ArrayList<>();
        
        // 2. Add pet names to the list
        petList.add("Bobby");
        petList.add("Max");
        petList.add("Charlie");
        petList.add("Buddy");
        petList.add("Lucy");
        
        // 3. Print the entire list using an enhanced for-loop
        System.out.println("Initial Pet List:");
        for (String pet : petList) {
            System.out.println(pet);
        }
        System.out.println();
        
        // 4. Search for a pet name entered by the user
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a pet name to search: ");
        String searchName = scanner.nextLine();
        
        if (petList.contains(searchName)) {
            System.out.println("Pet found!");
        } else {
            System.out.println("Pet not found.");
        }
        System.out.println();
        
        // 5. Remove a pet name entered by the user
        System.out.print("Enter a pet name to remove: ");
        String removeName = scanner.nextLine();
        
        if (petList.remove(removeName)) {
            System.out.println("Updated Pet List after removal:");
            for (String pet : petList) {
                System.out.println(pet);
            }
        } else {
            System.out.println("Pet not in list.");
        }
        System.out.println();
        
        // 6. BONUS: Use an iterator to remove all pet names that start with 'B'
        Iterator<String> iterator = petList.iterator();
        while (iterator.hasNext()) {
            String pet = iterator.next();
            if (pet.startsWith("B")) {
                iterator.remove();
            }
        }
        
        System.out.println("Updated Pet List after removing names starting with 'B':");
        for (String pet : petList) {
            System.out.println(pet);
        }
        
        scanner.close();
    }
}
