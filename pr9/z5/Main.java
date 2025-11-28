package ru.mirea.katerina.pr9.z5;

public class Main {
    public static void main(String[] args) {

        Circle[] circles = new Circle[5];

        circles[0] = new Circle(2.0);
        circles[1] = new Circle(3.0);
        circles[2] = new Circle(1.5);
        circles[3] = new Circle(4.0);
        circles[4] = new Circle(2.5);

        Circle largestCircle = circles[0];

        for (Circle circle : circles) {
            if (circle.getArea() > largestCircle.getArea()) {
                largestCircle = circle;
            }
        }

        System.out.println("Circle with the largest area has a radius: " + largestCircle.getArea());
        System.out.println("Its area is: " + largestCircle.getArea());
    }
}
