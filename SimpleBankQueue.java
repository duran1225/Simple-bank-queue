/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package simple.bank.queue;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class SimpleBankQueue {
private static Queue<Customer> queue = new LinkedList<>();
    private static int customerNumber = 1;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            displayMenu();
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 4.");
                scanner.next(); // Clear the invalid input
                choice = 0; //Invalid choice
                continue;
            }


            switch (choice) {
                case 1:
                    addCustomer();
                    break;
                case 2:
                    serveCustomer();
                    break;
                case 3:
                    viewQueue();
                    break;
                case 4:
                    System.out.println("Exiting program.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            System.out.println();

        } while (choice != 4);

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("Bank Queue Simulation");
        System.out.println("1. Add customer to queue");
        System.out.println("2. Serve next customer");
        System.out.println("3. View queue");
        System.out.println("4. Exit");
    }

    private static void addCustomer() {
        System.out.print("Enter customer name: ");
        String name = scanner.nextLine();
        Customer customer = new Customer(name, customerNumber++);
        queue.offer(customer);
        System.out.println(customer.getName() + " added to queue.");
        displayQueueStatus();
    }

    private static void serveCustomer() {
        if (queue.isEmpty()) {
            System.out.println("Queue is empty. No customer to serve.");
        } else {
            Customer customer = queue.poll();
            System.out.println(customer.getName() + " (Customer #" + customer.getNumber() + ") served.");
            displayQueueStatus();
        }
    }

    private static void viewQueue() {
        if (queue.isEmpty()) {
            System.out.println("Queue is empty.");
        } else {
            System.out.println("Current Queue:");
            for (Customer customer : queue) {
                System.out.println("- " + customer.getName() + " (Customer #" + customer.getNumber() + ")");
            }
        }
    }

    private static void displayQueueStatus() {
        System.out.println("Queue size: " + queue.size());
    }

    static class Customer {
        private String name;
        private int number;

        public Customer(String name, int number) {
            this.name = name;
            this.number = number;
        }

        public String getName() {
            return name;
        }

        public int getNumber() {
            return number;
        }
    }
}
    
    

