package org.example.pocs;

import java.util.concurrent.*;

public class RunThread {

    public static void run() throws ExecutionException, InterruptedException {
        creatThread();
        creatRunnable();
        lambda();
        execute();
        future();
        task();
        completableFuture();
        schedule();
        virtual();
    }

    public static void creatThread() {
        MyThread myThread = new MyThread();
        myThread.start();
    }

    public static void creatRunnable() {
        Thread myRunnable = new Thread(new MyRunnable());
        myRunnable.start();
    }

    public static void lambda() {
        new Thread(() -> System.out.println("Лямбда выражения: " + Thread.currentThread().getName())).start();
    }

    public static void execute() {
        try (ExecutorService executorService = Executors.newFixedThreadPool(5);) {
            executorService.submit(() -> System.out.println("Задача в пуле потоков: " + Thread.currentThread().getName()));
            executorService.execute(() -> System.out.println("Ещё одна задача: " + Thread.currentThread().getName()));
            executorService.shutdown();
        }
    }

    public static void future() throws ExecutionException, InterruptedException {
        try (ExecutorService executor = Executors.newSingleThreadExecutor();) {
            Future<String> future = executor.submit(() -> {
                Thread.sleep(1000);
                return "Это сообщение из будущего: " + Thread.currentThread().getName();
            });
            System.out.println(future.get());
        }
    }

    public static void task() {
        try (ForkJoinPool pool = new ForkJoinPool();) {
            System.out.println(pool.invoke(new MyTask()));
        }
    }

    public static void completableFuture() {
        CompletableFuture<String> completableFuture = CompletableFuture.supplyAsync(() ->
        {
            return "Результат completableFuture:  " + Thread.currentThread().getName();
        });
        System.out.println(completableFuture.join());
    }

    public static void schedule() {
        try (ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(1);) {
            scheduledExecutorService.schedule(() -> {
                System.out.println("Выполниться через 5 секунд: " + Thread.currentThread().getName());
            }, 5, TimeUnit.SECONDS);
            scheduledExecutorService.scheduleAtFixedRate(() -> {
                System.out.println("Периодическая задача: " + Thread.currentThread().getName());
            }, 0, 1, TimeUnit.SECONDS);
            scheduledExecutorService.shutdown();
        }
    }

    public static void virtual() {
        Thread.startVirtualThread(() -> {
            System.out.println("Виртуальный поток: " + Thread.ofVirtual().name("Vis1"));
        });

        try (ExecutorService virtualExecutorService = Executors.newVirtualThreadPerTaskExecutor()) {
            virtualExecutorService.submit(() -> {
                System.out.println("Задача в виртуальном потоке:  " + Thread.ofVirtual().name("Vis2"));
            });
        }
    }
}
