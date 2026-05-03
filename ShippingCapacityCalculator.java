public class ShippingCapacityCalculator {

    public int calculateMinimumCapacity(int[] weights, int days) {

        int minimumCapacity = findMaximumWeight(weights);
        int maximumCapacity = findTotalWeight(weights);

        while (minimumCapacity < maximumCapacity) {

            int middleCapacity = (minimumCapacity + maximumCapacity) / 2;

            if (checkIfCapacityIsEnough(weights, days, middleCapacity)) {
                maximumCapacity = middleCapacity;
            } else {
                minimumCapacity = middleCapacity + 1;
            }
        }

        return minimumCapacity;
    }

    private int findMaximumWeight(int[] weights) {
        int maxWeight = weights[0];

        for (int weight : weights) {
            if (weight > maxWeight) {
                maxWeight = weight;
            }
        }

        return maxWeight;
    }

    private int findTotalWeight(int[] weights) {
        int totalWeight = 0;

        for (int weight : weights) {
            totalWeight += weight;
        }

        return totalWeight;
    }

    private boolean checkIfCapacityIsEnough(int[] weights, int days, int capacity) {

        int requiredDays = 1;
        int currentLoad = 0;

        for (int weight : weights) {

            if (currentLoad + weight > capacity) {
                requiredDays++;
                currentLoad = 0;
            }

            currentLoad += weight;
        }

        return requiredDays <= days;
    }
}