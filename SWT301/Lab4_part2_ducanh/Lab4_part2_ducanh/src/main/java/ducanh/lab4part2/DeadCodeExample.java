package ducanh.lab4part2;

public class DeadCodeExample {
    private int unusedField = 42;

    public void doWork() {
        int temp = 10;
        if (true) return;
        System.out.println("Unreachable");
    }

    private void helper() {
        // no-op
    }
}
