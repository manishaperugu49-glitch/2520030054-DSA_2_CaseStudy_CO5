import java.util.*;

public class CO5_AirlineSortingOptimization {

    // Helper to reset data for clean benchmarking
    static int[] getOriginalData() {
        return new int[]{170, 45, 75, 90, 802, 24, 2, 66};
    }

    // 1. Merge Sort
    static void merge(int arr[], int l, int m, int r) {
        int n1 = m - l + 1, n2 = r - m;
        int L[] = new int[n1], R[] = new int[n2];
        for (int i = 0; i < n1; ++i) L[i] = arr[l + i];
        for (int j = 0; j < n2; ++j) R[j] = arr[m + 1 + j];
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) arr[k++] = (L[i] <= R[j]) ? L[i++] : R[j++];
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    static void mergeSort(int arr[], int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            mergeSort(arr, l, m);
            mergeSort(arr, m + 1, r);
            merge(arr, l, m, r);
        }
    }

    // 2. Quick Sort
    static int partition(int arr[], int low, int high) {
        int pivot = arr[high], i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
            }
        }
        int temp = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = temp;
        return i + 1;
    }

    static void quickSort(int arr[], int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    // 3. Heap Sort
    static void heapify(int arr[], int n, int i) {
        int largest = i, l = 2 * i + 1, r = 2 * i + 2;
        if (l < n && arr[l] > arr[largest]) largest = l;
        if (r < n && arr[r] > arr[largest]) largest = r;
        if (largest != i) {
            int temp = arr[i]; arr[i] = arr[largest]; arr[largest] = temp;
            heapify(arr, n, largest);
        }
    }

    static void heapSort(int arr[]) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) heapify(arr, n, i);
        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0]; arr[0] = arr[i]; arr[i] = temp;
            heapify(arr, i, 0);
        }
    }

    // 4. Counting Sort
    static void countingSort(int arr[]) {
        int n = arr.length, max = Arrays.stream(arr).max().orElse(0);
        int count[] = new int[max + 1], output[] = new int[n];
        for (int i : arr) count[i]++;
        for (int i = 1; i <= max; i++) count[i] += count[i - 1];
        for (int i = n - 1; i >= 0; i--) {
            output[count[arr[i]] - 1] = arr[i];
            count[arr[i]]--;
        }
        System.arraycopy(output, 0, arr, 0, n);
    }

    // 5. Radix Sort
    static void radixSort(int arr[]) {
        int max = Arrays.stream(arr).max().orElse(0);
        for (int exp = 1; max / exp > 0; exp *= 10) {
            int n = arr.length, output[] = new int[n], count[] = new int[10];
            for (int i = 0; i < n; i++) count[(arr[i] / exp) % 10]++;
            for (int i = 1; i < 10; i++) count[i] += count[i - 1];
            for (int i = n - 1; i >= 0; i--) {
                int digit = (arr[i] / exp) % 10;
                output[count[digit] - 1] = arr[i];
                count[digit]--;
            }
            System.arraycopy(output, 0, arr, 0, n);
        }
    }

    public static void main(String[] args) {
        System.out.println("=====================================================");
        System.out.println(" AIRLINE DATA SORTING OPTIMIZATION SYSTEM");
        System.out.println("=====================================================\n");

        // Merge Sort Execution
        int[] data1 = getOriginalData();
        mergeSort(data1, 0, data1.length - 1);
        System.out.println("Merge Sort Output:   " + Arrays.toString(data1));

        // Quick Sort Execution
        int[] data2 = getOriginalData();
        quickSort(data2, 0, data2.length - 1);
        System.out.println("Quick Sort Output:   " + Arrays.toString(data2));

        // Heap Sort Execution
        int[] data3 = getOriginalData();
        heapSort(data3);
        System.out.println("Heap Sort Output:    " + Arrays.toString(data3));

        // Counting Sort Execution
        int[] data4 = getOriginalData();
        countingSort(data4);
        System.out.println("Counting Sort Output:" + Arrays.toString(data4));

        // Radix Sort Execution
        int[] data5 = getOriginalData();
        radixSort(data5);
        System.out.println("Radix Sort Output:   " + Arrays.toString(data5));

        System.out.println("\n=====================================================");
        System.out.println("All algorithms executed successfully.");
    }
}