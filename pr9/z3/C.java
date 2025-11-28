package ru.mirea.katerina.pr9.z3;

public class C {
    public static void main(String[] args) {
        C instance = new C(); // Создаем экземпляр класса C
        instance.method1();   // Вызываем метод экземпляра
    }

    public void method1() {
        method2(); // Вызов статического метода
    }

    public static void method2() {
        Circle c = new Circle(5); // Создаем экземпляр Circle с радиусом 5
        System.out.println("What is area " + c.getArea()); // Вывод площади
    }
}
