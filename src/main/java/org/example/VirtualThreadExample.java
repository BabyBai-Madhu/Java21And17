package org.example;

import java.util.concurrent.*;

public class VirtualThreadExample implements Runnable {

    public void run() {

        System.out.println(
                "Current thread = " +
                        Thread.currentThread()
        );

        try {
            Thread.sleep(20);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class MainClass {

    public static void main(String[] args) {

        try (ExecutorService ex =
                     Executors.newVirtualThreadPerTaskExecutor()) {

            for (int i = 0; i <= 5; i++) {
                ex.execute(new MyExecutorService());
            }

        }

        System.out.println("All tasks completed");
    }
}


//output
-------------
//Creates a new virtual thread for each submitted task.

//6 tasks = 6 virtual threads.

//All 6 can make progress concurrently.

//No fixed-size worker thread pool.