/* Contestant.java:  
 * This class represents a contestant in a contest simulation.
 * It extends the Person class and includes methods to simulate coin flips and track positions.
 * It simulates a coin flip to determine if the contestant answers correctly or incorrectly.
 * Author: David Wilson
 * Last updated: March 23, 2025
 */

import java.util.Random;
// variables for Contestant class
public class Contestant extends Person {
    private int position;  
    private double totalPosition; 
    private int rounds; 

    // Constructor for Contestant
    public Contestant(String name, int age) {
        super(name, age);
        this.position = -1; 
        this.totalPosition = 0.0;
        this.rounds = 0;
    }

    // Method to set the contestant's position
    public void setPosition(int position) {
        this.position = position;
        this.totalPosition += position; 
        this.rounds++; 
    }

    // Method to get the average position
    public double getAveragePosition() {
        return rounds > 0 ? totalPosition / rounds : 0.0;
    }

    // Method to simulate a coin flip
    public boolean flipCoin() {
        Random rand = new Random();
        return rand.nextBoolean();
    }

    @Override
    public String toString() {
        return super.toString() + " | Position: " + position + " | Average Position: " + getAveragePosition();
    }
}
