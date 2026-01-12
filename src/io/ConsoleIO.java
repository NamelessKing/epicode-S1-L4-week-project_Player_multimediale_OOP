package io;

import java.util.Scanner;

public class ConsoleIO {
    private final Scanner scanner = new Scanner(System.in);

    public String readNonEmptyString(String prompt) {
        String s;
        do {
            System.out.print(prompt);
            s = scanner.nextLine().trim();
        } while (s.isEmpty());
        return s;
    }

    public int readIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt + " (" + min + "-" + max + "): ");
            String line = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException e) {
                // ignore, re-ask
            }
            System.out.println("Invalid input.");
        }
    }
}
