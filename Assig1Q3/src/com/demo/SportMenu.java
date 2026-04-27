package com.demo;

	import java.util.*;

	abstract class Employee {
	    static int count = 100;
	    protected int id;
	    protected String name, mobile, email, dept, designation, doj;

	    public Employee(String name, String mobile, String email, String dept, String designation, String doj) {
	        this.id = ++count;
	        this.name = name;
	        this.mobile = mobile;
	        this.email = email;
	        this.dept = dept;
	        this.designation = designation;
	        this.doj = doj;
	    }

	    public abstract double calculateSalary();

	    public void display() {
	        System.out.println(id + " " + name + " " + dept + " " + designation);
	    }

	    public int getId() { return id; }
	    public String getName() { return name; }
	    public String getDept() { return dept; }
	    public String getDesignation() { return designation; }
	}

	class SalariedEmp extends Employee {
	    double basic;

	    public SalariedEmp(String name, String mobile, String email, String dept, String designation, String doj, double basic) {
	        super(name, mobile, email, dept, designation, doj);
	        this.basic = basic;
	    }

	    public double calculateSalary() {
	        double da = 0.10 * basic;
	        double hra = 0.15 * basic;
	        double pf = 0.12 * basic;
	        return basic + da + hra - pf;
	    }
	}

	class ContractEmp extends Employee {
	    int hrs;
	    double rate;

	    public ContractEmp(String name, String mobile, String email, String dept, String designation, String doj, int hrs, double rate) {
	        super(name, mobile, email, dept, designation, doj);
	        this.hrs = hrs;
	        this.rate = rate;
	    }

	    public double calculateSalary() {
	        return hrs * rate;
	    }
	}

	// Vendor
	class Vendor extends Employee {
	    int noOfEmp;
	    double amount;

	    public Vendor(String name, String mobile, String email, String dept, String designation, String doj, int noOfEmp, double amount) {
	        super(name, mobile, email, dept, designation, doj);
	        this.noOfEmp = noOfEmp;
	        this.amount = amount;
	    }

	    public double calculateSalary() {
	        return amount + (0.18 * amount);
	    }
	}

	// Member
	class Member {
	    static int count = 200;
	    int id;
	    String name, mobile, email, type;
	    double amount;

	    public Member(String name, String mobile, String email, String type, double amount) {
	        this.id = ++count;
	        this.name = name;
	        this.mobile = mobile;
	        this.email = email;
	        this.type = type;
	        this.amount = amount;
	    }

	    public void display() {
	        System.out.println(id + " " + name + " " + type + " " + amount);
	    }
	}

	class VendorTel {
	    int vid;
	    String name, email, phone;
	    String[] products;

	    public VendorTel(int vid, String name, String email, String phone, String[] products) {
	        this.vid = vid;
	        this.name = name;
	        this.email = email;
	        this.phone = phone;
	        this.products = products;
	    }
	}

	class Customer {
	    int cid;
	    String name, email, creditClass, plan;
	    double discount;

	    public Customer(int cid, String name, String email, String creditClass, String plan, double discount) {
	        this.cid = cid;
	        this.name = name;
	        this.email = email;
	        this.creditClass = creditClass;
	        this.plan = plan;
	        this.discount = discount;
	    }
	}

	class IndividualCustomer extends Customer {
	    String phone;

	    public IndividualCustomer(int cid, String name, String email, String creditClass, String plan, double discount, String phone) {
	        super(cid, name, email, creditClass, plan, discount);
	        this.phone = phone;
	    }
	}

	class CompanyCustomer extends Customer {
	    String relationshipManager;
	    double creditLine;
	    int extensions;
	    String[] numbers;

	    public CompanyCustomer(int cid, String name, String email, String creditClass, String plan, double discount,
	                           String relationshipManager, double creditLine, int extensions, String[] numbers) {
	        super(cid, name, email, creditClass, plan, discount);
	        this.relationshipManager = relationshipManager;
	        this.creditLine = creditLine;
	        this.extensions = extensions;
	        this.numbers = numbers;
	    }
	}

	class Question {
	    int qno;
	    String q, op1, op2, op3, op4, ans;
	    int marks;

	    public Question(int qno, String q, String op1, String op2, String op3, String op4, String ans, int marks) {
	        this.qno = qno;
	        this.q = q;
	        this.op1 = op1;
	        this.op2 = op2;
	        this.op3 = op3;
	        this.op4 = op4;
	        this.ans = ans;
	        this.marks = marks;
	    }
	}

	class Exam {
	    String name;
	    Question[] qarr;

	    public Exam(String name, Question[] qarr) {
	        this.name = name;
	        this.qarr = qarr;
	    }

	    public void conduct() {
	        Scanner sc = new Scanner(System.in);
	        int score = 0;

	        for (Question q : qarr) {
	            System.out.println(q.q);
	            System.out.println(q.op1 + " " + q.op2 + " " + q.op3 + " " + q.op4);

	            String ans = sc.nextLine();
	            if (ans.equalsIgnoreCase(q.ans))
	                score += q.marks;
	        }

	        System.out.println("Score: " + score);

	        if (score >= 3)
	            System.out.println("Congratulations!");
	        else
	            System.out.println("Better luck next time");
	    }

	    static ArrayList<Employee> empList = new ArrayList<>();

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        while (true) {
	            System.out.println("\n===== MAIN MENU =====");
	            System.out.println("1. Sports Club");
	            System.out.println("2. Telecom Demo");
	            System.out.println("3. Exam System");
	            System.out.println("4. Exit");

	            int choice = sc.nextInt();

	            switch (choice) {

	                case 1:
	                    sportsClubMenu(sc);
	                    break;

	                case 2:
	                    telecomDemo();
	                    break;

	                case 3:
	                    examSystem(sc);
	                    break;

	                case 4:
	                    System.exit(0);
	            }
	        }
	    }
	    static void sportsClubMenu(Scanner sc) {
	        while (true) {
	            System.out.println("\n--- Sports Club ---");
	            System.out.println("1.Add Employee");
	            System.out.println("2.Display by Type");
	            System.out.println("3.Search by ID");
	            System.out.println("4.Search by Name");
	            System.out.println("5.Display All");
	            System.out.println("6.Salary by Designation");
	            System.out.println("7.Department wise");
	            System.out.println("8.Back");

	            int ch = sc.nextInt();

	            switch (ch) {
	                case 1:
	                    System.out.println("1.Salaried 2.Contract 3.Vendor");
	                    int type = sc.nextInt();
	                    sc.nextLine();

	                    System.out.println("Enter name:");
	                    String name = sc.nextLine();
	                    System.out.println("Enter mobile:");
	                    String mob = sc.nextLine();
	                    System.out.println("Enter email:");
	                    String email = sc.nextLine();
	                    System.out.println("Enter dept:");
	                    String dept = sc.nextLine();
	                    System.out.println("Enter designation:");
	                    String des = sc.nextLine();
	                    System.out.println("Enter DOJ:");
	                    String doj = sc.nextLine();

	                    if (type == 1) {
	                        System.out.println("Enter basic:");
	                        double basic = sc.nextDouble();
	                        empList.add(new SalariedEmp(name, mob, email, dept, des, doj, basic));
	                    } else if (type == 2) {
	                        System.out.println("Enter hrs & rate:");
	                        int hrs = sc.nextInt();
	                        double rate = sc.nextDouble();
	                        empList.add(new ContractEmp(name, mob, email, dept, des, doj, hrs, rate));
	                    } else {
	                        System.out.println("Enter noOfEmp & amount:");
	                        int n = sc.nextInt();
	                        double amt = sc.nextDouble();
	                        empList.add(new Vendor(name, mob, email, dept, des, doj, n, amt));
	                    }
	                    break;

	                case 2:
	                    System.out.println("1.Salaried 2.Contract 3.Vendor");
	                    int t = sc.nextInt();
	                    for (Employee e : empList) {
	                        if ((t == 1 && e instanceof SalariedEmp) ||
	                            (t == 2 && e instanceof ContractEmp) ||
	                            (t == 3 && e instanceof Vendor)) {
	                            e.display();
	                        }
	                    }
	                    break;

	                case 3:
	                    System.out.println("Enter ID:");
	                    int id = sc.nextInt();
	                    for (Employee e : empList)
	                        if (e.getId() == id)
	                            e.display();
	                    break;

	                case 4:
	                    sc.nextLine();
	                    System.out.println("Enter name:");
	                    String nm = sc.nextLine();
	                    for (Employee e : empList)
	                        if (e.getName().equalsIgnoreCase(nm))
	                            e.display();
	                    break;

	                case 5:
	                    for (Employee e : empList)
	                        e.display();
	                    break;

	                case 6:
	                    sc.nextLine();
	                    System.out.println("Enter designation:");
	                    String d = sc.nextLine();
	                    for (Employee e : empList)
	                        if (e.getDesignation().equalsIgnoreCase(d))
	                            System.out.println(e.getName() + " Salary: " + e.calculateSalary());
	                    break;

	                case 7:
	                    sc.nextLine();
	                    System.out.println("Enter department:");
	                    String dep = sc.nextLine();
	                    int count = 0;
	                    for (Employee e : empList) {
	                        if (e.getDept().equalsIgnoreCase(dep) && count < 5) {
	                            e.display();
	                            count++;
	                        }
	                    }
	                    break;

	                case 8:
	                    return;
	            }
	        }
	    }

	    static void telecomDemo() {
	        System.out.println("\nTelecom hierarchy created successfully (demo purpose).");
	    }

	    static void examSystem(Scanner sc) {

	        Question[] javaQ = {
	            new Question(1,"Java is?","A.Language","B.Fruit","C.Car","D.None","A",1),
	            new Question(2,"JVM?","A.Yes","B.No","C.Maybe","D.None","A",1),
	            new Question(3,"OOP?","A.Yes","B.No","C.Maybe","D.None","A",1),
	            new Question(4,"Class?","A.Yes","B.No","C.Maybe","D.None","A",1),
	            new Question(5,"Object?","A.Yes","B.No","C.Maybe","D.None","A",1)
	        };

	        Question[] htmlQ = {
	            new Question(1,"HTML stands for?","A.Hyper","B.High","C.Low","D.None","A",1),
	            new Question(2,"Tag?","A.Yes","B.No","C.Maybe","D.None","A",1),
	            new Question(3,"Body?","A.Yes","B.No","C.Maybe","D.None","A",1),
	            new Question(4,"Head?","A.Yes","B.No","C.Maybe","D.None","A",1),
	            new Question(5,"Div?","A.Yes","B.No","C.Maybe","D.None","A",1)
	        };

	        Exam javaExam = new Exam("Java", javaQ);
	        Exam htmlExam = new Exam("HTML", htmlQ);

	        System.out.println("1.Java 2.HTML");
	        int ch = sc.nextInt();
	        sc.nextLine();

	        if (ch == 1)
	            javaExam.conduct();
	        else
	            htmlExam.conduct();
	    }
	}