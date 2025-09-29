/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cricketapplication;

/**
 *
 * @author RC_Student_Lab
 */
import java.util.Scanner;

public class CricketApplication {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get input from user
        System.out.print("The cricketer name: ");
        String batsman = input.nextLine();

        System.out.print("Enter the stadium: ");
        String stadium = input.nextLine();

        System.out.print("Enter the total runs scored by " + batsman + " at " + stadium + " : ");
        int runsScored = input.nextInt();

        CricketRunsScored report = new CricketRunsScored(batsman, stadium, runsScored);

        // Print report
        report.printCricketRunsScored();

        input.close(); 
    }
}
