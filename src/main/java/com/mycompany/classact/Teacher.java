/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classact;

/**
 *
 * @author danie
 */
public final class Teacher {
    private String Teachname;
    private int Teachage;
    
    public Teacher(String Teachname, int Teachage) {
        setName(Teachname);
        setAge(Teachage);
    }

    public String getTeachName() {
        return Teachname;
    }

    public int getTeachAge() {
        return Teachage;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("Invalid name. Keeping previous value.");
            return;
        }
        this.Teachname = name;
    }

    public void setAge(int age) {
        if (age <= 0) {
            System.out.println("Invalid age. Age must be positive. Keeping previous age.");
            return;
        }
        this.Teachage = age;
    }

    public void displayInfo() {
        System.out.println("Student name: " + Teachname);
        System.out.println("Student age: " + Teachage);
    }
}


