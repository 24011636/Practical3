/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages;

import static java.lang.Character.UnicodeBlock.of;

/**
 *
 * @author 24011636
 */
public class Percentages {

    public static void main(String[] args) {
         
      double num1 = 2.0;  
      double num2 = 5.0;
    double percentage =  computePercent(num1 ,num2);
      
    System.out.println("2.0 is" + percentage + "of 5.0" );
    }
        
      public static double computePercent(double num1,double num2) { 
        
       return(num1/num2)*100;
       
    }
}
