import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    static String inputString() {
        while (true) {
            System.out.print("Введіть рядок (мін. 2 слова по 3+ символи): ");
            String line = sc.nextLine().trim();
            String[] words = line.split("\\s+");
            boolean ok = words.length >= 2;
            for (String w : words) {
                if (w.length() < 3) ok = false;
            }
            if (ok) return line;
            System.out.println("Некоректний рядок, спробуйте ще раз.");
        }
    }

    static String reverseString(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    static String reverseEachWord(String s) {
        String[] words = s.split("\\s+");
        for (int i = 0; i < words.length; i++) {
            words[i] = reverseString(words[i]);
        }
        return String.join(" ", words);
    }

    public static void main(String[] args) {
        String text = inputString();
        while (true) {
            System.out.print("1 - весь рядок, 2 - кожне слово, 0 - вихід: ");
            String c = sc.nextLine().trim();
            if (c.equals("1")) System.out.println(reverseString(text));
            else if (c.equals("2")) System.out.println(reverseEachWord(text));
            else if (c.equals("0")) break;
            else System.out.println("Невірний вибір.");
        }
    }
}