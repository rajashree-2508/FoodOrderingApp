package org.example;
import java.util.*;
public class FoodOrderingApp {
     public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            Map<Integer, String> foodMenu = new HashMap<>();
            Map<Integer, Integer> foodPrice = new HashMap<>();

            foodMenu.put(1, "Vada Pav");
            foodPrice.put(1, 20);

            foodMenu.put(2, "Misal Pav");
            foodPrice.put(2, 50);

            foodMenu.put(3, "Pav Bhaji");
            foodPrice.put(3, 60);

            foodMenu.put(4, "Masala Dosa");
            foodPrice.put(4, 70);

            int totalBill = 0;
            char choice;

            System.out.println("---- Welcome to Food Ordering App ----");

            do {
                System.out.println("Menu:");
                for (int i : foodMenu.keySet()) {
                    System.out.println(i + ". " + foodMenu.get(i) + " - ₹" + foodPrice.get(i));
                }

                System.out.print("Enter item number: ");
                int item = sc.nextInt();

                if (foodMenu.containsKey(item)) {
                    totalBill += foodPrice.get(item);
                    System.out.println(foodMenu.get(item) + " added to your order.");
                } else {
                    System.out.println("Invalid choice!");
                }

                System.out.print("Do you want to order more? (y/n): ");
                choice = sc.next().charAt(0);

            } while (choice == 'y' || choice == 'Y');

            System.out.println("Your total bill: ₹" + totalBill);
            System.out.println("Thank you! Visit again 😊");

            sc.close();
        }
    }


