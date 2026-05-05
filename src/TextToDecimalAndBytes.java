import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class TextToDecimalAndBytes {

    // a=1, b=2, ... z=26 (nur Buchstaben)
    private static int charToNumber(char c) {
        c = Character.toLowerCase(c);
        if (c < 'a' || c > 'z') return -1;
        return (c - 'a') + 1;
    }

    private static String toDecimalMapping(String text) {
        StringBuilder sb = new StringBuilder();

        for (char c : text.toCharArray()) {
            int value = charToNumber(c);
            if (value != -1) {
                sb.append(value).append(" ");
            } else {
                sb.append("? ");
            }
        }

        return sb.toString().trim();
    }

    private static String toByteValues(String text) {
        byte[] bytes = text.getBytes(StandardCharsets.UTF_8);
        StringBuilder sb = new StringBuilder();

        for (byte b : bytes) {
            int unsigned = b & 0xFF;
            sb.append(unsigned).append(" ");
        }

        return sb.toString().trim();
    }

    private static String bytesToBinary(String text) {
        byte[] bytes = text.getBytes(StandardCharsets.UTF_8);
        StringBuilder sb = new StringBuilder();

        for (byte b : bytes) {
            String binary = String.format("%8s", Integer.toBinaryString(b & 0xFF))
                    .replace(' ', '0');
            sb.append(binary).append(" ");
        }

        return sb.toString().trim();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Text eingeben: ");
        String input = scanner.nextLine();

        System.out.printf("\n\nEingabe: %s%n", input);
        System.out.println("\n--- Auswertung ---");
        System.out.println("Dezimal (a=1...z=26): " + toDecimalMapping(input));
        System.out.println("Bytes (UTF-8):        " + toByteValues(input));
        System.out.println("Bytes (binär):        " + bytesToBinary(input));
    }
}