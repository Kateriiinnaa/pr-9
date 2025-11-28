package ru.mirea.katerina.pr9.z6;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        StopWatch stopwatch = new StopWatch();

        stopwatch.start();
        System.out.println("Секундомер запущен...");

        Thread.sleep(5000);

        stopwatch.stop();
        System.out.println("Секундомер остановлен.");

        long elapsedTime = stopwatch.getElapsedTime();
        System.out.println("Прошедшее время: " + elapsedTime + " миллисекунд.");
    }
}
