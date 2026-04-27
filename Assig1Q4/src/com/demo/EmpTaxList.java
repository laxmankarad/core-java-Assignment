package com.demo;
import java.util.*;

class Employee implements Comparable<Employee> {
 int id;
 String name, dept, designation;
 double sal;

 public Employee(int id, String name, double sal, String dept, String designation) {
     this.id = id;
     this.name = name;
     this.sal = sal;
     this.dept = dept;
     this.designation = designation;
 }

 public int compareTo(Employee e) {
     return this.id - e.id;
 }

 public boolean equals(Object o) {
     if (this == o) return true;
     if (!(o instanceof Employee)) return false;
     Employee e = (Employee) o;
     return this.id == e.id;
 }

 public int hashCode() {
     return id;
 }

 public String toString() {
     return id + " " + name + " " + dept + " " + designation + " " + sal;
 }
}
abstract class Product {
 int id;
 String name, mfgDate;
 double price;

 public Product(int id, String name, String mfgDate, double price) {
     this.id = id;
     this.name = name;
     this.mfgDate = mfgDate;
     this.price = price;
 }

 abstract double calculateTax();
}

class PerishableProduct extends Product {
 String expDate;

 public PerishableProduct(int id, String name, String mfgDate, String expDate, double price) {
     super(id, name, mfgDate, price);
     this.expDate = expDate;
 }

 double calculateTax() {
     return 0.05 * price;
 }
}

class NonPerishableProduct extends Product {
 String category;

 public NonPerishableProduct(int id, String name, String mfgDate, String category, double price) {
     super(id, name, mfgDate, price);
     this.category = category;
 }

 double calculateTax() {
     return 0.15 * price + 100;
 }
}
class Player {
 int id;
 String name, speciality;

 public Player(int id, String name, String speciality) {
     this.id = id;
     this.name = name;
     this.speciality = speciality;
 }
}

class Team {
 int teamId;
 String tname, coach;
 ArrayList<Player> players = new ArrayList<>();

 public Team(int id, String name, String coach) {
     this.teamId = id;
     this.tname = name;
     this.coach = coach;
 }
}

class Student {
 int sid;
 String name, bdate, degree;
 double marks;

 public Student(int sid, String name, String bdate, String degree, double marks) {
     this.sid = sid;
     this.name = name;
     this.bdate = bdate;
     this.degree = degree;
     this.marks = marks;
 }

 public boolean equals(Object o) {
     if (!(o instanceof Student)) return false;
     return this.sid == ((Student) o).sid;
 }

 public int hashCode() {
     return sid;
 }

 public String toString() {
     return sid + " " + name + " " + degree;
 }
}
public class EmpTaxList {

 static Scanner sc = new Scanner(System.in);

 static HashSet<Employee> empSet = new HashSet<>();
 static TreeMap<Integer, Employee> empMap = new TreeMap<>();
 static ArrayList<Team> teams = new ArrayList<>();
 static HashMap<Student, HashSet<String>> studentMap = new HashMap<>();

 public static void main(String[] args) {

     while (true) {
         System.out.println("\n===== MAIN MENU =====");
         System.out.println("1. Employee (HashSet + TreeMap)");
         System.out.println("2. Product");
         System.out.println("3. IPL Team");
         System.out.println("4. Student Skill Map");
         System.out.println("5. Exit");

         int ch = sc.nextInt();

         switch (ch) {
             case 1: employeeMenu(); break;
             case 2: productDemo(); break;
             case 3: teamMenu(); break;
             case 4: studentMenu(); break;
             case 5: System.exit(0);
         }
     }
 }

 static void employeeMenu() {
     System.out.println("Enter id name sal dept designation:");
     int id = sc.nextInt();
     String name = sc.next();
     double sal = sc.nextDouble();
     String dept = sc.next();
     String des = sc.next();

     Employee e = new Employee(id, name, sal, dept, des);

     empSet.add(e);
     empMap.put(id, e);

     System.out.println("Employees in HashSet:");
     for (Employee emp : empSet)
         System.out.println(emp);

     System.out.println("Employees in TreeMap:");
     for (Employee emp : empMap.values())
         System.out.println(emp);
 }

 static void productDemo() {
     System.out.println("1.Perishable 2.NonPerishable");
     int ch = sc.nextInt();

     if (ch == 1) {
         Product p = new PerishableProduct(1, "Milk", "1-1-24", "5-1-24", 100);
         System.out.println("Tax: " + p.calculateTax());
     } else {
         Product p = new NonPerishableProduct(2, "Chair", "1-1-24", "Furniture", 1000);
         System.out.println("Tax: " + p.calculateTax());
     }
 }

 static void teamMenu() {
     while (true) {
         System.out.println("\n1.Add Team 2.Delete Team 3.Add Player 4.Delete Player");
         System.out.println("5.Display Batsman 6.Search by speciality 7.Change Coach 8.Exit");

         int ch = sc.nextInt();

         switch (ch) {
             case 1:
                 System.out.println("Enter id name coach:");
                 teams.add(new Team(sc.nextInt(), sc.next(), sc.next()));
                 break;

             case 2:
                 System.out.println("Enter team id:");
                 int tid = sc.nextInt();
                 teams.removeIf(t -> t.teamId == tid);
                 break;

             case 3:
                 System.out.println("Enter team id:");
                 int id = sc.nextInt();
                 for (Team t : teams) {
                     if (t.teamId == id) {
                         System.out.println("Enter player id name speciality:");
                         t.players.add(new Player(sc.nextInt(), sc.next(), sc.next()));
                     }
                 }
                 break;

             case 4:
                 System.out.println("Enter player id:");
                 int pid = sc.nextInt();
                 for (Team t : teams)
                     t.players.removeIf(p -> p.id == pid);
                 break;

             case 5:
                 for (Team t : teams)
                     for (Player p : t.players)
                         if (p.speciality.equalsIgnoreCase("batsman"))
                             System.out.println(p.name);
                 break;

             case 6:
                 System.out.println("Enter speciality:");
                 String sp = sc.next();
                 for (Team t : teams)
                     for (Player p : t.players)
                         if (p.speciality.equalsIgnoreCase(sp))
                             System.out.println(p.name);
                 break;

             case 7:
                 System.out.println("Enter team id:");
                 int tId = sc.nextInt();
                 for (Team t : teams)
                     if (t.teamId == tId) {
                         System.out.println("Enter new coach:");
                         t.coach = sc.next();
                     }
                 break;

             case 8:
                 return;
         }
     }
 }

 // ================= STUDENT MENU =================
 static void studentMenu() {
     while (true) {
         System.out.println("\n1.Add Student 2.Add Skill 3.Delete Student");
         System.out.println("4.Delete Skill 5.Search by Skill 6.Search by Degree 7.Exit");

         int ch = sc.nextInt();

         switch (ch) {
             case 1:
                 System.out.println("Enter sid name bdate degree marks:");
                 Student s = new Student(sc.nextInt(), sc.next(), sc.next(), sc.next(), sc.nextDouble());
                 studentMap.put(s, new HashSet<>());
                 break;

             case 2:
                 System.out.println("Enter sid and skill:");
                 int sid = sc.nextInt();
                 String skill = sc.next();
                 for (Student st : studentMap.keySet())
                     if (st.sid == sid)
                         studentMap.get(st).add(skill);
                 break;

             case 3:
                 System.out.println("Enter sid:");
                 int id = sc.nextInt();
                 studentMap.keySet().removeIf(st -> st.sid == id);
                 break;

             case 4:
                 System.out.println("Enter sid and skill:");
                 int sid2 = sc.nextInt();
                 String sk = sc.next();
                 for (Student st : studentMap.keySet())
                     if (st.sid == sid2)
                         studentMap.get(st).remove(sk);
                 break;

             case 5:
                 System.out.println("Enter skill:");
                 String s1 = sc.next();
                 for (Student st : studentMap.keySet())
                     if (studentMap.get(st).contains(s1))
                         System.out.println(st);
                 break;

             case 6:
                 System.out.println("Enter degree:");
                 String deg = sc.next();
                 for (Student st : studentMap.keySet())
                     if (st.degree.equalsIgnoreCase(deg))
                         System.out.println(st);
                 break;

             case 7:
                 return;
         }
     }
 }
}
