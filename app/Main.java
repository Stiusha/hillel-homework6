public class Main {
    public static void main(String[] args) {
        int minRange = 1;
        int maxRange = 6;
        sumRange(minRange, maxRange);
    }

    public static void sumRange(int minRange, int maxRange) {
        int sum = 0;
        int counter = 0;
        for (int i = minRange; i <= maxRange; i++) {
            sum += i;
            counter++;
            System.out.println(counter + ") Num is " + i + ", sum is " + sum);
        }
        System.out.println("-------------------");
        System.out.println("Sum of numbers is " + sum);
    }
}