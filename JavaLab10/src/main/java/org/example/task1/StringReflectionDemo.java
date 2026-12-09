package org.example.task1;

import java.lang.reflect.Field;
import java.util.Scanner;

public class StringReflectionDemo {

    // Метод для зміни значення рядка через рефлексію
    public static void modifyString(String target, String replacement) throws Exception {
        Field valueField = String.class.getDeclaredField("value");
        valueField.setAccessible(true);

        Field coderField = String.class.getDeclaredField("coder");
        coderField.setAccessible(true);

        // Беремо внутрішній масив байтів та кодування нового рядка
        byte[] newValue = (byte[]) valueField.get(replacement);
        byte newCoder = (byte) coderField.get(replacement);

        // Підміняємо поля в цільовому рядку
        valueField.set(target, newValue.clone());
        coderField.set(target, newCoder);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Спосіб 1: рядок, створений як строковий літерал
            String literalStr = "Hello, Java!";
            String programmaticReplacement = "Modified Literal!";

            System.out.println("=== Спосіб 1: Строковий літерал ===");
            System.out.println("До зміни:    " + literalStr);
            modifyString(literalStr, programmaticReplacement);
            System.out.println("Після зміни: " + literalStr);
            System.out.println("Перевірка літералу в пулі (\"Hello, Java!\"): " + "Hello, Java!");

            // Спосіб 2: рядок, введений з клавіатури
            System.out.println("\n=== Спосіб 2: Введення з клавіатури ===");
            System.out.print("Введіть початковий рядок: ");
            String inputStr = scanner.nextLine();

            System.out.print("Введіть нове значення для заміни: ");
            String replacementStr = scanner.nextLine();

            System.out.println("До зміни:    " + inputStr);
            modifyString(inputStr, replacementStr);
            System.out.println("Після зміни: " + inputStr);

        } catch (Exception e) {
            System.out.println("Помилка рефлексії: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}