package ru.mirea.katerina.pr9.z6;

public class StopWatch {
    private long startTime;
    private long endTime;

    public StopWatch() {
        startTime = System.currentTimeMillis(); // Получаем текущее время в миллисекундах
        endTime = 0; // Инициализация endTime
    }

    public void start() {
        startTime = System.currentTimeMillis(); // Сбрасываем startTime
    }

    public void stop() {
        endTime = System.currentTimeMillis(); // Устанавливаем endTime
    }

    public long getElapsedTime() {
        return endTime - startTime;
    }

    public long getStartTime() {
        return startTime;
    }

    public long getEndTime() {
        return endTime;
    }
}
