package com.yurii.pavlenko;

/**
 * Main application that prints a message based on the current Season enum.
 */
public class Solution {
    public static void main(String[] args) {
        // Initialize the variable with SUMMER
        Season currentSeason = Season.SUMMER;

        System.out.println("Current Season: " + currentSeason);

        // Switch logic for personalized messages
        switch (currentSeason) {
            case WINTER:
                System.out.println("Message: Skiing time! Watch out for the snow!");
                break;
            case SPRING:
                System.out.println("Message: Flowers are blooming! Nature is waking up!");
                break;
            case SUMMER:
                System.out.println("Message: Vacation time! Enjoy the sun!");
                break;
            case AUTUMN:
                System.out.println("Message: Beautiful golden leaves! Time for a cozy tea.");
                break;
            default:
                System.out.println("Message: Have a great day!");
                break;
        }
    }
}