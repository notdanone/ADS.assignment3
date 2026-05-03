import java.util.Scanner;

public class MainProgram {

    public static void main(String[] args) {

        Scanner inputReader = new Scanner(System.in);

        // TASK 1
        System.out.println("Task 1:");
        String firstWord = inputReader.nextLine();
        String secondWord = inputReader.nextLine();

        AnagramChecker anagramChecker = new AnagramChecker();
        if (anagramChecker.checkIfAnagram(firstWord, secondWord)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

        // TASK 2
        System.out.println("\nTask 2:");
        int size = inputReader.nextInt();
        int[] numbers = new int[size];

        for (int index = 0; index < size; index++) {
            numbers[index] = inputReader.nextInt();
        }

        int kthPosition = inputReader.nextInt();

        NumberArrayProcessor processor = new NumberArrayProcessor();
        System.out.println(processor.findKthSmallest(numbers, kthPosition));

        // TASK 3
        System.out.println("\nTask 3:");
        int medianSize = inputReader.nextInt();
        int[] medianArray = new int[medianSize];

        for (int index = 0; index < medianSize; index++) {
            medianArray[index] = inputReader.nextInt();
        }

        System.out.println(processor.findMedianValue(medianArray));

        // TASK 4
        System.out.println("\nTask 4:");
        int weightCount = inputReader.nextInt();
        int[] weights = new int[weightCount];

        for (int index = 0; index < weightCount; index++) {
            weights[index] = inputReader.nextInt();
        }

        int days = inputReader.nextInt();

        ShippingCapacityCalculator calculator = new ShippingCapacityCalculator();
        System.out.println(calculator.calculateMinimumCapacity(weights, days));
    }
}