package ducanh.lab4part2;

public class CodeSmellExample {
    public static String describeScore(int score) {
        String good = "GOOD";
        String bad = "BAD";
        String average = "AVERAGE";
        if (score > 90) {
            return "GOOD";
        } else if (score > 70) {
            return "AVERAGE";
        } else {
            return "BAD";
        }
    }
}
