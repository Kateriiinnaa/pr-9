package ru.mirea.katerina.pr9.dop;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Создаем массив случайных чисел
        int[] array = new int[100000];
        Random random = new Random();
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(1000000);
        }


        StopWatch stopwatch = new StopWatch();

        stopwatch.start();
        System.out.println("Сортировка методом выбора...");

        selectionSort(array);

        stopwatch.stop();
        System.out.println("Сортировка завершена.");

        long elapsedTime = stopwatch.getElapsedTime();
        System.out.println("Прошедшее время (мс): " + elapsedTime);
    }

    public static void selectionSort(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = array[minIndex];
            array[minIndex] = array[i];
            array[i] = temp;
        }
    }
}
