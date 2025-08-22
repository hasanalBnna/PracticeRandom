/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practice;

import java.util.Scanner;

/**
 *
 * @author Banna
 */
public class Practice {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("enter a number:");
        int num=sc.nextInt();
        
        if(num%2 == 0){
            System.out.println("even");
        }else
            System.out.println("odd");
    }
    
}
