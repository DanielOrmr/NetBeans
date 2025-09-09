package com.mycompany.classact;

public class Student {
    private String name;
    private int age;
    
    public Student(String name, int age) {
        setName(name);
        setAge(age);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("Invalid name. Keeping previous value.");
            return;
        }
        this.name = name;
    }

    public void setAge(int age) {
        if (age <= 0) {
            System.out.println("Invalid age. Age must be positive. Keeping previous age.");
            return;
        }
        this.age = age;
    }

    public void displayInfo() {
        System.out.println("Student name: " + name);
        System.out.println("Student age: " + age);
    }
}
