/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classact;

import javax.swing.JOptionPane;

/**
 *
 * @author danie
 */
public class MainApp {
    public static void main(String[] args){
        String guiName = JOptionPane.showInputDialog("Enter name:");
        String guiAgeStr = JOptionPane.showInputDialog("Enter age:");
        int guiAge = Integer.parseInt(guiAgeStr);
        
        String guiteachName = JOptionPane.showInputDialog("Enter Teacher name:");
        String guiteachAgeStr = JOptionPane.showInputDialog("Enter Teacher age:");
        int guiteachAge = Integer.parseInt(guiAgeStr);

        Student s = new Student(guiName, guiAge);
        Teacher t = new Teacher(guiteachName, guiteachAge);
        JOptionPane.showMessageDialog(null, "Name: " + s.getName() + "\n" + "Age: " + s.getAge());
        JOptionPane.showMessageDialog(null, "Teacher Name: " + t.getTeachName() + "\n" + "Teacher Age: " + t.getTeachAge());
      
        System.out.println("Age (getter): " + s.getAge());
        
        s.setName("Alice");
        s.setAge(22);
       
        
        s.setName("   ");
        s.setAge(-5);
    }
}
