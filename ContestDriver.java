/* ContestDriver.java:
 * This program simulates a contest where contestants are shuffled based on correct or incorrect answers.
 * It creates a list of contestants and simulates multiple rounds using LinkedList instead of ArrayList.
 * Author: David Wilson
 * Last updated: March 23, 2025
 */

 import java.util.LinkedList;
 import java.util.Random;
 
 public class ContestDriver {
     public static void main(String[] args) {
         System.out.println("Starting Simulation");
 
         // Initialize the Contestants
         int numContestants = 43;  // Can later be increased
         LinkedList<Contestant> contestants = new LinkedList<>();
 
         // Create and add Contestants to the list
         Random rand = new Random();
         for (int i = 0; i < numContestants; i++) {
             int randomAge = rand.nextInt(81) + 20; 
             contestants.add(new Contestant("Contestant " + (i + 1), randomAge));
         }
 
         // Simulate the rounds
         int numRounds = 10;
         for (int round = 0; round < numRounds; round++) {
             System.out.println("\nRound " + (round + 1));
 
             for (int i = 0; i < contestants.size(); i++) {
                 Contestant contestant = contestants.get(i);
                 boolean correct = contestant.flipCoin();
 
                 contestants.remove(i);
                 if (correct) {
                     contestants.addFirst(contestant); // Move to the front
                 } else {
                     contestants.addLast(contestant); // Move to the back
                 }
                 contestant.setPosition(i);
             }
         }
 
         // After all rounds, print the final statistics
         System.out.println("\nFinal Statistics:");
         for (Contestant contestant : contestants) {
             System.out.println(contestant);
         }
 
         // Measure execution time
         long startTime = System.nanoTime();
         for (int round = 0; round < numRounds; round++) {
             for (int i = 0; i < contestants.size(); i++) {
                 Contestant contestant = contestants.get(i);
                 boolean correct = contestant.flipCoin();
 
                 contestants.remove(i);
                 if (correct) {
                     contestants.addFirst(contestant);
                 } else {
                     contestants.addLast(contestant);
                 }
                 contestant.setPosition(i);
             }
         }
         long endTime = System.nanoTime();
         long duration = (endTime - startTime);
         System.out.println("\nExecution Time: " + duration + " nanoseconds");
 
         System.out.println("Finished");
     }
 }
 
