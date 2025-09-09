/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.LinkedList;
import java.util.Queue;

public class TaskScheduler {
    public static void main(String[] args) {
        
        Queue<String> tasks = new LinkedList<>();
        tasks.add("Email");
        tasks.add("Report");
        tasks.add("Meeting");
        tasks.add("Code Review");
        tasks.add("Presentation");

        
        while (!tasks.isEmpty()) {
            
            String currentTask = tasks.poll(); 
            System.out.println("Processing task: " + currentTask);
        }
    }
}

