package com.demo;

import java.util.*;
import java.util.concurrent.*;

class AddTask implements Callable<Integer> {
    int a, b, c;

    public AddTask(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public Integer call() {
        return a + b + c;
}

    public static void main(String[] args) throws Exception {

      
        List<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 51; i++) {
            numbers.add(i);
        }

      
        ExecutorService service = Executors.newFixedThreadPool(5);

        List<Future<Integer>> futures = new ArrayList<>();

     
        for (int i = 0; i < numbers.size(); i += 3) {

            int a = numbers.get(i);
            int b = (i + 1 < numbers.size()) ? numbers.get(i + 1) : 0;
            int c = (i + 2 < numbers.size()) ? numbers.get(i + 2) : 0;

            AddTask task = new AddTask(a, b, c);

            Future<Integer> future = service.submit(task);
            futures.add(future);
        }

     
        int total = 0;
        for (Future<Integer> f : futures) {
            total += f.get();
        }

        System.out.println("Total Sum = " + total);

        service.shutdown();
    }
}
