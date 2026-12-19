package sorting ;
public class BubbleSort {
    public static void main(String[] args) {
        int[] array = {9, 4, 7, 1, 3};
        int swaps = 0;

        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - 1 - i; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swaps++;
                }
            }
        }

        System.out.print("Sorted: ");
        for (int value : array) {
            System.out.print(value + " ");
        }
        System.out.println();
        System.out.println("Swaps: " + swaps);
    }
}