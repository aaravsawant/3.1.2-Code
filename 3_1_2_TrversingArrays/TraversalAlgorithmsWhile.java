public class TraversalAlgorithmsWhile {

    private static int[] goals = {1, 2, 0, 3, 2, 4, 2, 1, 0, 2, 0, 1, 3, 2};
    private static String[] misc = {"A", "B", "C", "D", "E", "F"};

    public static void main(String[] args) {

        algorithm1();
        System.out.println();

        algorithm2();
        System.out.println();

        algorithm3();
        System.out.println();

        algorithm4();
        System.out.println();
    }

    // Algorithm 1 (while):
    // Print when the previous game had no goals
    public static void algorithm1() {
        int p = 1;    // start at 1 so p-1 is valid
        while (p < goals.length) {
            if (goals[p - 1] == 0) {
                System.out.println("Previous game had no goals!");
            }
            p++;
        }
    }

    // Algorithm 2 (while):
    // Sum all goals
    public static void algorithm2() {
        int n = 0;
        int sum = 0;
        while (n < goals.length) {
            sum += goals[n];
            n++;
        }
        System.out.println("All goals: " + sum);
    }

    // Algorithm 3 (while):
    // Print misc backwards
    public static void algorithm3() {
        int j = misc.length - 1;
        while (j >= 0) {
            System.out.print(misc[j] + " ");
            j--;
        }
        System.out.println();
    }

    // Algorithm 4 (while):
    // Print every other element starting at index 1 → B D F
    public static void algorithm4() {
        int skip = 1;
        while (skip < misc.length) {
            System.out.print(misc[skip] + " ");
            skip += 2;
        }
        System.out.println();
    }
}
