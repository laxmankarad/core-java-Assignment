package com.demo;

import java.io.*;
import java.util.*;

class Product implements Serializable {
    int id;
    String name;
    int qty;
    double price;

    public Product(int id, String name, int qty, double price) {
        this.id = id;
        this.name = name;
        this.qty = qty;
        this.price = price;
    }
}

class Buffer {
    Product product;
    boolean available = false;

    synchronized void put(Product p) {
        try {
            while (available)
                wait();

            product = p;
            available = true;
            notify();

        } catch (Exception e) {
        }
    }

  
    synchronized Product get() {
        Product p = null;
        try {
            while (!available)
                wait();

            p = product;
            available = false;
            notify();

        } catch (Exception e) {
        }
        return p;
    }
}
class Producer extends Thread {
    Buffer buffer;

    public Producer(Buffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        try {
            ObjectInputStream ois =
                    new ObjectInputStream(new FileInputStream("productdata.dat"));

            ArrayList<Product> list =
                    (ArrayList<Product>) ois.readObject();

            for (Product p : list) {
                buffer.put(p);
                System.out.println("Produced: " + p.name);
            }

         
            buffer.put(null);

            ois.close();

        } catch (Exception e) {
            System.out.println("Error in Producer");
        }
    }
}

class Consumer extends Thread {
    Buffer buffer;

    public Consumer(Buffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        try {
            BufferedWriter bw =
                    new BufferedWriter(new FileWriter("productamount.dat"));

            while (true) {
                Product p = buffer.get();

                if (p == null)
                    break;

                double amount = (p.qty * p.price) + (0.10 * p.price);

                String data = p.id + ":" + p.name + ":" + p.qty + ":" +
                              p.price + ":" + amount;

                bw.write(data);
                bw.newLine();

                System.out.println("Consumed: " + p.name);
            }

            bw.close();

        } catch (Exception e) {
            System.out.println("Error in Consumer");
    }
}


    public static void main(String[] args) {

        Buffer buffer = new Buffer();

        Producer p = new Producer(buffer);
        Consumer c = new Consumer(buffer);

        p.start();
        c.start();
    }
}