package org.example.core;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;
import java.util.function.Consumer;

public final class Console {
    private final Scanner input;
    private final PrintStream output;

    private Console(Scanner input, PrintStream output) {
        this.input = input;
        this.output = output;
    }

    public static void launch(InputStream input, PrintStream output, Consumer<Console> screen) {
        try (Scanner scanner = new Scanner(input)) {
            screen.accept(new Console(scanner, output));
        } catch (EndOfInput end) {
            output.println("\nEnd of input. Goodbye.");
        }
    }

    public PrintStream out() {
        return output;
    }

    public int menu(String heading, String options, int min, int max) {
        output.println("\n=== " + heading + " ===");
        output.print(options);
        return integer("Choose an option: ", min, max);
    }

    public int integer(String prompt, int min, int max) {
        while (true) {
            try {
                int value = Integer.parseInt(line(prompt));
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // Retry with the same range.
            }
            output.printf("Enter a whole number from %d to %d.%n", min, max);
        }
    }

    public String text(String prompt) {
        while (true) {
            String value = line(prompt);
            if (!value.isEmpty()) {
                return value;
            }
            output.println("Enter a non-empty value.");
        }
    }

    public int[] integers(int size) {
        int[] values = new int[size];
        int count = 0;
        while (count < size) {
            String[] tokens = text("Enter " + (size - count) + " remaining integers (space-separated): ")
                    .split("\\s+");
            if (tokens.length > size - count) {
                output.println("Too many values on that line. Try again.");
                continue;
            }
            try {
                for (int i = 0; i < tokens.length; i++) {
                    values[count + i] = Integer.parseInt(tokens[i]);
                }
                count += tokens.length;
            } catch (NumberFormatException invalid) {
                output.println("Use whole numbers in the 32-bit integer range. Try the line again.");
            }
        }
        return values;
    }

    private String line(String prompt) {
        output.print(prompt);
        if (!input.hasNextLine()) {
            throw new EndOfInput();
        }
        return input.nextLine().strip();
    }

    private static final class EndOfInput extends RuntimeException {
        private static final long serialVersionUID = 1L;
    }
}
