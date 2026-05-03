public class NumberArrayProcessor {

    public int findKthSmallest(int[] numbers, int position) {
        ManualSorter.sortIntegerArray(numbers);
        return numbers[position - 1];
    }

    public int findMedianValue(int[] numbers) {
        ManualSorter.sortIntegerArray(numbers);
        return numbers[numbers.length / 2];
    }
}