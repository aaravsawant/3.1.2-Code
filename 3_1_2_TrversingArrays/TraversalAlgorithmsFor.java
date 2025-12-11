public class TraversalAlgorithmsFor {

    // sample data from the worksheet
    private static int[] goals = {1, 2, 0, 3, 2, 4, 2, 1, 0, 2, 0, 1, 3, 2};
    private static String[] misc = {"A", "B", "C", "D", "E", "F"};

    public static void main(String[] args) {
        algorithm1();   // previous game had no goals
        System.out.println();

        algorithm2();   // sum of all goals
        System.out.println();

        algorithm3();   // print misc in reverse order
        System.out.println();

        algorithm4();   // print every other letter starting at B
        System.out.println();
    }

    // Algorithm 1: print when the previous game had no goals
    public static void algorithm1() {
        for (int p = 1; p < goals.length; p++) {   // start at 1 to use p-1 safely
            if (goals[p - 1] == 0) {
                System.out.println("Previous game had no goals!");
            }
        }
    }

    // Algorithm 2: sum all goals
    public static void algorithm2() {
        int sum = 0;
        for (int n = 0; n < goals.length; n++) {   // go through every index
            sum += goals[n];
        }
        System.out.println("All goals: " + sum);   // should be 23
    }

    // Algorithm 3: print misc backwards
    public static void algorithm3() {
        for (int j = misc.length - 1; j >= 0; j--) {
            System.out.print(misc[j] + " ");
        }
        System.out.println();  // newline
    }

    // Algorithm 4: print every other element starting at index 1 (B, D, F)
    public static void algorithm4() {
        for (int skip = 1; skip < misc.length; skip += 2) {
            System.out.print(misc[skip] + " ");
        }
        System.out.println();  // newline
    }
}
