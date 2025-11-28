package ru.mirea.katerina.pr9.z2;

public class Test {
    int count;

    public static void main(String[] args) {
        // Код для запуска программы
    }

    public int getCount() {
        return count;
    }

    public int factorial(int n) {
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
