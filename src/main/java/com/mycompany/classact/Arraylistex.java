/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classact;
import java.util.ArrayList;
import java.util.Collections;
import static java.util.Collections.list;
import java.util.LinkedList;
import java.util.List;
import java.util.Iterator;
/**
 *
 * @author danie
 */
// 1. Create and print ArrayList
public class Arraylistex {
    public static void main(String[] args){
     ArrayList<String> Colours = new ArrayList<>();
     Colours.add("Blue");
     Colours.add("Pink");
     Colours.add("Red");
     Colours.add("Orange");
     Colours.add("Green");
//   3.  insert at first
     Colours.addFirst("Black");
     Iterator<String> iterator = Colours.iterator();
//          4. retrive elemnet by index
        System.out.println("Retrived index 1 is: " + Colours.get(1));
//       5.  Update arrayList element
        Colours.set(2, "Purple");
        System.out.println("Your updated element is: Purple" );
//    
//         6. remove 3rd element
        Colours.remove(3);
        System.out.println("Removed item was: Red " );
//        7. Search element in ArrayList
     if(Colours.contains("Orange")){
         System.out.println("Found Orange!");
     } else{
         System.out.println("Not Found.");
     }
//     8. Sort ArrayList
    Collections.sort(Colours);
    System.out.println(Colours);
//    9. Copy ArrayList
      ArrayList <String> copyColours = new ArrayList<>(Colours);
      System.out.println("Copied list: " + copyColours);
//      10. Shuffle ArrayList.
        Collections.shuffle(Colours);
            System.out.println("Your Shuffled list is: " + Colours);
//      11. Reverse ArrayList elements
        List<String> rev = Colours.reversed();
        System.out.println("Your reversed list: " + rev);         
//    2.  iterate ArrayList Elemnts
     for (var colored: Colours) {
          System.out.println("Your colors are: " + colored);
     }

//     12. Extract Sublist from ArrayList
        List<String> subList = Colours.subList(1, 3);
        System.out.println("Extracted sublist: " + subList);

//     13. Compare Two ArrayLists
        ArrayList<String> compareList = new ArrayList<>(copyColours);
        System.out.println("Are lists equal? " + Colours.equals(compareList));

//     14. Swap ArrayList Elements
        Collections.swap(Colours, 0, 1);
        System.out.println("After swapping first and second elements: " + Colours);

//     15. Join Two ArrayLists
        ArrayList<String> newColors = new ArrayList<>();
        newColors.add("Yellow");
        newColors.add("White");
        Colours.addAll(newColors);
        System.out.println("After joining two lists: " + Colours);

//     16. Clone ArrayList
        ArrayList<String> clonedList = (ArrayList<String>) Colours.clone();
        System.out.println("Cloned list: " + clonedList);

//     17. Clear ArrayList
        clonedList.clear();
        System.out.println("After clearing cloned list: " + clonedList);

//     18. Check if ArrayList is Empty
        System.out.println("Is cloned list empty? " + clonedList.isEmpty());

//     19. Trim ArrayList Capacity
        Colours.trimToSize();
        System.out.println("ArrayList capacity trimmed");

//     20. Increase ArrayList Capacity
        Colours.ensureCapacity(20);
        System.out.println("Ensured capacity for at least 20 elements");

//     21. Replace Second Element
        Colours.set(1, "Gold");
        System.out.println("After replacing second element: " + Colours);

//     22. Print Elements by Position
        System.out.println("Printing elements by position:");
        for (int i = 0; i < Colours.size(); i++) {
            System.out.println("Position " + i + ": " + Colours.get(i));
        }
}}