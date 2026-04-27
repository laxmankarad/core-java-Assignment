package com.demo;

import java.util.*;

public class TreeMapDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

     
        TreeMap<String, List<String>> cityTrees = new TreeMap<>();

    
        System.out.print("Enter number of cities: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter city name: ");
            String city = sc.nextLine();

            System.out.print("Enter number of trees: ");
            int t = sc.nextInt();
            sc.nextLine();

            List<String> trees = new ArrayList<>();
            for (int j = 0; j < t; j++) {
                System.out.print("Enter tree name: ");
                trees.add(sc.nextLine());
            }

            cityTrees.put(city, trees);
        }

        int choice;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Find list of trees for a city");
            System.out.println("2. Delete list of a city");
            System.out.println("3. Add new entry");
            System.out.println("4. Display all cities and trees");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // 1. Find list of trees
                case 1:
                    System.out.print("Enter city name: ");
                    String searchCity = sc.nextLine();

                    if (cityTrees.containsKey(searchCity)) {
                        System.out.println("Trees in " + searchCity + ": " + cityTrees.get(searchCity));
                    } else {
                        System.out.println("City not found!");
                    }
                    break;

                // 2. Delete city
                case 2:
                    System.out.print("Enter city name to delete: ");
                    String delCity = sc.nextLine();

                    if (cityTrees.remove(delCity) != null) {
                        System.out.println("City deleted successfully.");
                    } else {
                        System.out.println("City not found!");
                    }
                    break;

                // 3. Add new entry
                case 3:
                    System.out.print("Enter city name: ");
                    String newCity = sc.nextLine();

                    if (cityTrees.containsKey(newCity)) {
                        System.out.println("City already exists!");
                    } else {
                        System.out.print("Enter number of trees: ");
                        int t = sc.nextInt();
                        sc.nextLine();

                        List<String> trees = new ArrayList<>();
                        for (int i = 0; i < t; i++) {
                            System.out.print("Enter tree name: ");
                            trees.add(sc.nextLine());
                        }

                        cityTrees.put(newCity, trees);
                        System.out.println("Entry added successfully.");
                    }
                    break;

           
                case 4:
                    System.out.println("\n--- Using Iterator ---");
                    Iterator<Map.Entry<String, List<String>>> it = cityTrees.entrySet().iterator();

                    while (it.hasNext()) {
                        Map.Entry<String, List<String>> entry = it.next();
                        System.out.println(entry.getKey() + " -> " + entry.getValue());
                    }

                    System.out.println("\n--- Using For-Each ---");
                    for (Map.Entry<String, List<String>> entry : cityTrees.entrySet()) {
                        System.out.println(entry.getKey() + " -> " + entry.getValue());
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}