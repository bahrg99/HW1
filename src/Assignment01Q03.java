public class Assignment01Q03 {
    public static void main(String[] args) {
        int x = Integer.parseInt(args[0]); // you: read x from the input
        System.out.println("The first " + x + " Fibonacci numbers are:");

        int numOdd = 0;
        int a = 1; // the two hands
        int b = 1;

        for (int i = 0; i < x; i++) {
            System.out.print(a); // print the current number
            if (i < x - 1)
                System.out.print(" ");

            if (a % 2 == 1) { // count it if it's odd
                numOdd = numOdd + 1;
            }

            int next = a + b; // you: step forward
            a = b;
            b = next;
        }
        System.out.println();

        System.out.println("The number of odd numbers is: " + numOdd);
    }
}