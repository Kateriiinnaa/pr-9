package ru.mirea.katerina.pr9.z4;

public class TestDate {
    public static void main(String[] args) {
        java.util.Date[] dates = new java.util.Date[10];

        // Инициализируем первый элемент массива
        dates[0] = new java.util.Date(); // Создаем новый объект Date

        // Печатаем элементы массива
        System.out.println(dates[0]);             // Выводит текущую дату и время
        System.out.println(dates[0].toString());  // Выводит текущую дату и время
    }
}
