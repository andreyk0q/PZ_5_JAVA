public class SortFloatArray {

    // Метод 1: Сортування бульбашкою (Bubble Sort) — за спаданням
    public static void bubbleSort(float[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] < arr[j + 1]) { 
                    float temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Метод 2: Сортування вибором (Selection Sort) — за спаданням
    public static void selectionSort(float[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] > arr[maxIndex]) { 
                    maxIndex = j;
                }
            }
            
            float temp = arr[maxIndex];
            arr[maxIndex] = arr[i];
            arr[i] = temp;
        }
    }

    // Метод для виведення масиву
    public static void printArray(float[] arr) {
        for (float num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // Головний метод
    public static void main(String[] args) {
        float[] array1 = {3.4f, 1.2f, 5.8f, 2.9f, 4.1f};
        float[] array2 = array1.clone();

        System.out.println("Початковий масив:");
        printArray(array1);

        bubbleSort(array1);
        System.out.println("Після Bubble Sort (за спаданням):");
        printArray(array1);

        selectionSort(array2);
        System.out.println("Після Selection Sort (за спаданням):");
        printArray(array2);
    }
}
