/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cricketapplication;

/**
 *
 * @author RC_Student_Lab
 */
class CricketRunsScored extends Cricket {

    // Constructor
    public CricketRunsScored(String batsman, String stadium, int runsScored) {
        super(batsman, stadium, runsScored); // call parent constructor
    }

    // Method to print the report
    public void printCricketRunsScored() {
        System.out.println("\nBATSMAN RUNS SCORED REPORT");
        System.out.println("*****************************");
        System.out.println("BATSMAN: " + getBatsman());
        System.out.println("STADIUM: " + getStadium());
        System.out.println("TOTAL RUNS SCORED: " + getRunsScored());
        System.out.println("*****************************");
    }
}

