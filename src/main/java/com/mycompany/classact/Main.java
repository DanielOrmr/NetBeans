/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.classact;

/**
 *
 * @author danie
 */
public class Main{
    public static void main(String[] args){
        Person person = new Person();
        person.setName("John");
        System.out.println("Name: " + person.getName());
        
    }
}
class Person {
    private String name;
    
    public String getName(){
        return name;
    }
    public void setName(String names){
        this.name = names;
    }
}