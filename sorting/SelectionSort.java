package sorting;

public class SelectionSort {
    public static void main(String[] args) {
        int[] array = {29, 10, 14, 37, 13};

        for (int i = 0; i < array.length - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < array.length; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = array[i];
            array[i] = array[minIndex];
            array[minIndex] = temp;

            System.out.print("Pass " + (i + 1) + ": ");
            printArray(array);
        }

        System.out.print("Final sorted array: ");
        printArray(array);
    }

    private static void printArray(int[] array) {
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}