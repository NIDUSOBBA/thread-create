package org.example;

import org.example.pocs.RunThread;

import java.util.concurrent.ExecutionException;

public class Main {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        RunThread.run();
    }
}