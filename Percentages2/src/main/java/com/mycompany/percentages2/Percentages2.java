/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages2;

/**
 *
 * @author 24011636
 */
import java.util.Scanner;
public class Percentages2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter num1: ");
        double num1 = sc.nextDouble();
        System.out.println("Enter num2: ");
        double num2 = sc.nextDouble();
        
        double percentage = computePercentage(num1 ,num2);
        System.out.println(num1 + " is " + percentage + "%" + " of " + num2);
        
        
    }

    public static double computePercentage(double num1, double num2) {
        return (num1/num2)*100;
        
    }
}