package ducanh.lab4part2;

public class CodeSmellExample_Fixed {
    private static final String RATING_GOOD = "GOOD";
    private static final String RATING_AVERAGE = "AVERAGE";
    private static final String RATING_BAD = "BAD";
    private static final int THRESHOLD_GOOD = 90;
    private static final int THRESHOLD_AVERAGE = 70;

    public static String describeScore(int score) {
        if (score > THRESHOLD_GOOD) {
            return RATING_GOOD;
        } else if (score > THRESHOLD_AVERAGE) {
            return RATING_AVERAGE;
        } else {
            return RATING_BAD;
        }
    }
}
