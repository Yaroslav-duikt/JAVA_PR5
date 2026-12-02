package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TestAutomaton automaton = new TestAutomaton();
        FixedTestAutomaton fixedAutomaton = new FixedTestAutomaton();

        System.out.println("=== Завдання 1. Автомат за схемою ===");
        String[] examples = {"abcTESTabc", "abcTES", "abcTE", "abcT", "abc"};
        for (String example : examples) {
            System.out.println("\"" + example + "\" -> " + automaton.process(example));
        }
        System.out.println();

        System.out.println("=== Завдання 3*. Рядки, на яких автомат за схемою помиляється ===");
        String[] problemStrings = {"TTEST", "TTTTEST", "TETEST", "TETETETEST", "abcTETESTabc"};
        for (String problem : problemStrings) {
            System.out.println("\"" + problem + "\": за схемою -> " + automaton.process(problem)
                    + ", виправлений -> " + fixedAutomaton.process(problem));
        }
        System.out.println();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть свій рядок: ");
        if (scanner.hasNextLine()) {
            String input = scanner.nextLine();
            System.out.println("За схемою -> " + automaton.process(input));
            System.out.println("Виправлений -> " + fixedAutomaton.process(input));
        }
        scanner.close();
    }
}
