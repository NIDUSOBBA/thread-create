package org.example.pocs;

import java.util.concurrent.RecursiveTask;

public class MyTask extends RecursiveTask<String> {

    @Override
    protected String compute() {
        return "Возвращаем рекурсивную задачу: " + Thread.currentThread().getName();
    }
}
