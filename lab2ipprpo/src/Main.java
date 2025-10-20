package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

<<<<<<< HEAD
        System.out.print("Введите целое число: ");

=======
        
        if (!scanner.hasNextInt()) {
            System.out.println("Ошибка: введено не целое число!");
            return;
        }
>>>>>>> feature/input-check
        int n = scanner.nextInt();

        if (n % 2 == 0) {
            System.out.println("чётное");
        } else {
            System.out.println("нечётное");
        }
    }
}
