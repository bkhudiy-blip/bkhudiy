package homework.h10;

public class T1 {
    public char kthCharacter(int k) {
        StringBuilder word = new StringBuilder("a");

        while (word.length() < k) {
            int len = word.length();
            for (int i = 0; i < len; i++) {
                char next = (char) (word.charAt(i) + 1);
                word.append(next);
            }
        }

        return word.charAt(k - 1);
    }
}
