/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab8;

/**
 *
 * @author User
 */
public class Activity4 {
    public static void main(String[] args) {
        int[][] studentData = {
            {1, 78, 90, 40, 75},
            {2, 90, 83, 75, 68},
            {3, 40, 80, 53, 69},
            {4, 75, 80, 98, 95},
            {5, 64, 50, 41, 70}
        };

        for (int row = 0; row < studentData.length; row++) {
            int total = 0;
   
            for (int col = 1; col < studentData[row].length; col++) {
                total += studentData[row][col];
            }
            System.out.println("Student ID: " + studentData[row][0] + " | Total Marks: " + total);
        }
    }
}