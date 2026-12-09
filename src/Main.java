public class Main {

    public static boolean parenthesesCheck(String s) {
        int open = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(') {
                open++;
            } else if (ch == ')') {
                open--;
                if (open < 0) {
                    return false;
                }
            } else {
                return false;
            }
        }

        return open == 0;
    }

    public static String reverseInteger(int n) {
        String text = String.valueOf(n);
        boolean isNegative = text.startsWith("-");
        int start = isNegative ? 1 : 0;

        StringBuilder reversed = new StringBuilder();
        for (int i = text.length() - 1; i >= start; i--) {
            reversed.append(text.charAt(i));
        }

        return isNegative ? "-" + reversed : reversed.toString();
    }


    public static String encryptThis(String input) {
        String[] words = input.split(" ", -1);
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            if (i > 0) {
                result.append(" ");
            }
            result.append(encryptWord(words[i]));
        }

        return result.toString();
    }

    private static String encryptWord(String word) {
        if (word.isEmpty()) {
            return "";
        }

        char[] letters = word.toCharArray();
        if (letters.length > 1) {
            char temp = letters[1];
            letters[1] = letters[letters.length - 1];
            letters[letters.length - 1] = temp;
        }

        return (int) letters[0] + new String(letters, 1, letters.length - 1);
    }


    public static String decipherThis(String input) {
        String[] words = input.split(" ", -1);
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            if (i > 0) {
                result.append(" ");
            }
            result.append(decipherWord(words[i]));
        }

        return result.toString();
    }

    private static String decipherWord(String word) {
        if (word.isEmpty()) {
            return "";
        }

        int i = 0;
        while (i < word.length() && Character.isDigit(word.charAt(i))) {
            i++;
        }

        char firstLetter = (char) Integer.parseInt(word.substring(0, i));
        char[] rest = word.substring(i).toCharArray();

        if (rest.length > 1) {
            char temp = rest[0];
            rest[0] = rest[rest.length - 1];
            rest[rest.length - 1] = temp;
        }

        return firstLetter + new String(rest);
    }

}