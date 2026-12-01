/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studentinfromationsystem;

public class StudentInfromationSystem {

    public static void main(String[] args) {
        
        String name = "Intan Sahrizah";
        String studentId = "S12345";

        int mark1 = 85;
        int mark2 = 78;

        int total = mark1 + mark2;

        System.out.println("Name: " + name);
        System.out.println("Student ID: " + studentId);
        System.out.println("Total Mark: " + total);

        if (total >= 160) {
            System.out.println("Result: Excellent");
        } else if (total >= 120) {
            System.out.println("Result: Good");
        } else {
            System.out.println("Result: Needs Improvement");
        }
    }
}
