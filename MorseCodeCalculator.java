import java.util.*;

public class MorseCodeCalculator {

    private static final Map<Character, String> MORSE_CODE_DICT =
            new HashMap<>();

    private static final Map<String, Character> REVERSE_MORSE_CODE_DICT =
            new HashMap<>();

    static {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

        String[] codes = {
            ".-", "-...", "-.-.", "-..", ".", "..-.",
            "--.", "....", "..", ".---", "-.-", ".-..",
            "--", "-.", "---", ".--.", "--.-", ".-.",
            "...", "-", "..-", "...-", ".--", "-..-",
            "-.--", "--..",
            "-----", ".----", "..---", "...--", "....-",
            ".....", "-....", "--...", "---..", "----."
        };

        for (int i = 0; i < characters.length(); i++) {
            MORSE_CODE_DICT.put(characters.charAt(i), codes[i]);
            REVERSE_MORSE_CODE_DICT.put(codes[i], characters.charAt(i));
        }

        MORSE_CODE_DICT.put(' ', "/");
        REVERSE_MORSE_CODE_DICT.put("/", ' ');
        MORSE_CODE_DICT.put('-', "-....-");
        REVERSE_MORSE_CODE_DICT.put("-....-", '-');
    }

    public static String textToMorse(String text) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toUpperCase(Locale.ROOT).toCharArray()) {
            if (!MORSE_CODE_DICT.containsKey(c)) {
                throw new IllegalArgumentException(
                    "Unsupported character: " + c);
            }
            result.append(MORSE_CODE_DICT.get(c)).append(" ");
        }

        return result.toString().trim();
    }

    public static String morseToText(String morse) {
        StringBuilder result = new StringBuilder();

        for (String code : morse.trim().split("\\s+")) {
            if (!REVERSE_MORSE_CODE_DICT.containsKey(code)) {
                throw new IllegalArgumentException(
                    "Invalid Morse code: " + code);
            }
            result.append(REVERSE_MORSE_CODE_DICT.get(code));
        }

        return result.toString();
    }

    public static long calculate(long a, long b, String operator) {
        switch (operator) {
            case "+":
                return Math.addExact(a, b);
            case "-":
                return Math.subtractExact(a, b);
            case "*":
                return Math.multiplyExact(a, b);
            case "/":
                if (b == 0) {
                    throw new ArithmeticException(
                        "Cannot divide by zero.");
                }
                if (a == Long.MIN_VALUE && b == -1) {
                    throw new ArithmeticException("Integer overflow.");
                }
                return a / b;
            default:
                throw new IllegalArgumentException(
                    "Invalid operator.");
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Morse Code Calculator ===");
            System.out.println("1. Text to Morse Code");
            System.out.println("2. Morse Code to Text");
            System.out.println("3. Morse Code Arithmetic");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Enter English text: ");
                        System.out.println("Morse Code: " +
                            textToMorse(scanner.nextLine()));
                        break;

                    case "2":
                        System.out.print("Enter Morse code: ");
                        System.out.println("Decoded Text: " +
                            morseToText(scanner.nextLine()));
                        break;

                    case "3":
                        System.out.print("Enter first number in Morse: ");
                        long a = Long.parseLong(
                            morseToText(scanner.nextLine()));

                        System.out.print("Enter operator (+, -, *, /): ");
                        String operator = scanner.nextLine().trim();

                        System.out.print("Enter second number in Morse: ");
                        long b = Long.parseLong(
                            morseToText(scanner.nextLine()));

                        long result = calculate(a, b, operator);

                        System.out.println("Result: " + result);
                        System.out.println("Morse Result: " +
                            textToMorse(String.valueOf(result)));
                        break;

                    case "4":
                        System.out.println("Thank you!");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
