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

            System.out.println("Enter tree names:");
            for (int j = 0; j < t; j++) {
                trees.add(sc.nextLine());
            }

            cityTrees.put(city, trees);
        }

        int choice;
        do {
            System.out.println("\n1. Find trees for a city");
            System.out.println("2. Delete city entry");
            System.out.println("3. Add new entry");
            System.out.println("4. Display all (Iterator & foreach)");
            System.out.println("5. Add new tree to existing city");
            System.out.println("6. Find cities by tree name");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

            
                case 1:
                    System.out.print("Enter city: ");
                    String searchCity = sc.nextLine();

                    if (cityTrees.containsKey(searchCity)) {
                        System.out.println("Trees: " + cityTrees.get(searchCity));
                    } else {
                        System.out.println("City not found!");
                    }
                    break;

          
                case 2:
                    System.out.print("Enter city to delete: ");
                    String delCity = sc.nextLine();

                    if (cityTrees.remove(delCity) != null) {
                        System.out.println("Deleted successfully.");
                    } else {
                        System.out.println("City not found!");
                    }
                    break;

           
                case 3:
                    System.out.print("Enter city name: ");
                    String newCity = sc.nextLine();

                    if (cityTrees.containsKey(newCity)) {
                        System.out.println("City already exists!");
                    } else {
                        System.out.print("Enter number of trees: ");
                        int t = sc.nextInt();
                        sc.nextLine();

                        List<String> newTrees = new ArrayList<>();

                        System.out.println("Enter tree names:");
                        for (int i = 0; i < t; i++) {
                            newTrees.add(sc.nextLine());
                        }

                        cityTrees.put(newCity, newTrees);
                        System.out.println("Added successfully.");
                    }
                    break;

               
                case 4:
                    System.out.println("\n--- Using Iterator ---");
                    Iterator<Map.Entry<String, List<String>>> it = cityTrees.entrySet().iterator();

                    while (it.hasNext()) {
                        Map.Entry<String, List<String>> entry = it.next();
                        System.out.println(entry.getKey() + " -> " + entry.getValue());
                    }

                    System.out.println("\n--- Using foreach ---");
                    for (Map.Entry<String, List<String>> entry : cityTrees.entrySet()) {
                        System.out.println(entry.getKey() + " -> " + entry.getValue());
                    }
                    break;

              
                case 5:
                    System.out.print("Enter city name: ");
                    String cityName = sc.nextLine();

                    if (cityTrees.containsKey(cityName)) {
                        System.out.print("Enter tree to add: ");
                        String newTree = sc.nextLine();

                        cityTrees.get(cityName).add(newTree);
                        System.out.println("Tree added successfully.");
                    } else {
                        System.out.println("City not found!");
                    }
                    break;

            
                case 6:
                    System.out.print("Enter tree name: ");
                    String treeSearch = sc.nextLine();

                    boolean found = false;

                    System.out.println("Cities with tree '" + treeSearch + "':");
                    for (Map.Entry<String, List<String>> entry : cityTrees.entrySet()) {
                        if (entry.getValue().contains(treeSearch)) {
                            System.out.println(entry.getKey());
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No city contains this tree.");
                    }
                    break;

                case 7:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}