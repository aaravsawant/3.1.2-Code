public class TraversingWithWhile {

    public static void main(String[] args) {

        int[] goals = {1, 2, 0, 3, 2, 4, 2, 1, 0, 2, 0, 1, 3, 2};

        // Q10 — Change conditional to goals[i] >= 1 (for your screenshot)
        System.out.println("Q10 Output:");
        int i = 0;
        while (i < goals.length && goals[i] >= 1) {
            System.out.println("Game " + (i + 1) + ": " + goals[i]);
            i++;
        }

        // Reset and run Q11 — condition goals[i] == 0
        System.out.println("\nQ11 Output:");
        i = 0;
        while (i < goals.length && goals[i] == 0) {
            System.out.println("Game " + (i + 1) + ": " + goals[i]);
            i++;
        }

        // Q12 — Hand-trace version (simple while traversal to print all)
        System.out.println("\nFull traversal (Q12):");
        i = 0;
        while (i < goals.length) {
            System.out.println("Game " + (i + 1) + ": " + goals[i]);
            i++;
        }
    }
}
