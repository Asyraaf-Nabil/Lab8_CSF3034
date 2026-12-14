/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab8;

/**
 *
 * @author User
 */
import java.util.Scanner;

public class Activity5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[][] temp = new double[12][2];
        double sumHigh = 0;
        double sumLow = 0;

        for (int i = 0; i < 12; i++) {
            System.out.print("Month " + (i + 1) + " - Enter highest temperature: ");
            temp[i][0] = input.nextDouble();

            System.out.print("Month " + (i + 1) + " - Enter lowest temperature: ");
            temp[i][1] = input.nextDouble();

            sumHigh += temp[i][0];
            sumLow += temp[i][1];
        }


        double highestTemp = temp[0][0];
        double lowestTemp = temp[0][1];

        for (int i = 1; i < 12; i++) {
            if (temp[i][0] > highestTemp) {
                highestTemp = temp[i][0];
            }
            if (temp[i][1] < lowestTemp) {
                lowestTemp = temp[i][1];
            }
        }

        double avgHigh = sumHigh / 12;
        double avgLow = sumLow / 12;

        System.out.printf("\nAverage High Temperature: %.2f\n", avgHigh);
        System.out.printf("Average Low Temperature: %.2f\n", avgLow);
        System.out.println("Highest Temperature of the Year: " + highestTemp);
        System.out.println("Lowest Temperature of the Year: " + lowestTemp);
    }
}