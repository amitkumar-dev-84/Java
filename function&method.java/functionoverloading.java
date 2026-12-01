public class functionoverloading {

    // Function to calculate sum of 2 numbers
    public static int Sum(int a, int b) {
        return a + b;
    }

    // Function to calculate sum of 3 numbers
    public static int Sum(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String args[]) {

        System.out.println(Sum(3, 5));

        System.out.println(Sum(5, 2, 1));
    }
}