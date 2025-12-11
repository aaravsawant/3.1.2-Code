public class TraversingWithFor {

    public static void main(String[] args) {

        int[] goals = {1, 2, 0, 3, 2, 4, 2, 1, 0, 2, 0, 1, 3, 2};

        // Q7 — For loop: print goals from last game to first
        System.out.println("Reverse order:");
        for (int i = goals.length - 1; i >= 0; i--) {
            System.out.println("Game " + (i + 1) + ": " + goals[i]);
        }

        // Q8 — Every other goal in reverse order
        System.out.println("\nEvery other goal in reverse:");
        for (int i = goals.length - 1; i >= 0; i -= 2) {
            System.out.println("Game " + (i + 1) + ": " + goals[i]);
        }
    }
}
