package ducanh.lab4part2;

public class NullPointerExample_Fixed {
    public static int getNameLength(String name) {
        if (name == null) return 0;
        return name.length();
    }

    public static int add(int a, int b) {
        return a + b;
    }
}
