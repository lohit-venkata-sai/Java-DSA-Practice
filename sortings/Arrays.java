class Arrays {
    public static void main(String[] args) {
        int[] arr = { 3, 2, 5, 1, 9, 0, 6 };
        // BubbleSort(arr);
        // SelectionSort(arr);
        // InsertionSort(arr);
        // MergeSort(arr, 0, arr.length - 1);
        // print(arr, "MergeSort");
        QuickSort(arr, 0, arr.length - 1);
        print(arr, "QuickSort");
    }

    public static void print(int[] arr, String str) {
        int n = arr.length;
        System.out.print(str + " :");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void swap(int[] arr, int f, int s) {
        int temp = arr[f];
        arr[f] = arr[s];
        arr[s] = temp;
    }

    public static void BubbleSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                }
            }
        }
        print(arr, "BubbleSort");
    }

    public static void SelectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] > arr[j]) {
                    swap(arr, i, j);
                }
            }
        }
        print(arr, "SelectionSort");
    }

    public static void InsertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            for (int j = i - 1; j > -1; j--) {
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                } else {
                    break;
                }
            }
        }
        print(arr, "InsertiionSort");
    }

    public static void MergeSort(int[] arr, int s, int e) {
        if (s == e)
            return;
        int m = (s + e) / 2;
        MergeSort(arr, s, m);
        MergeSort(arr, m + 1, e);
        Merge(arr, s, m, e);
    }

    public static void Merge(int[] arr, int s, int m, int e) {
        int[] temp = new int[e - s + 1];
        int i = s;
        int j = m + 1;
        int k = 0;

        while (i <= m && j <= e) {
            if (arr[i] < arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= m) {
            temp[k++] = arr[i++];
        }
        while (j <= e) {
            temp[k++] = arr[j++];
        }
        for (int t = 0; t < temp.length; t++) {
            arr[s + t] = temp[t];
        }
    }

    public static int Partition(int[] arr, int i, int j) {
        int pivote = i;
        while (i < j) {
            while (arr[i] < arr[pivote]) {
                i++;
            }
            while (arr[j] > arr[pivote]) {
                j--;
            }
            swap(arr, i, j);
        }
        swap(arr, pivote, j);
        return j;
    }

    public static void QuickSort(int[] arr, int i, int j) {
        if (i < j) {
            int partitionIndex = Partition(arr, i, j);
            QuickSort(arr, partitionIndex + 1, j);
            QuickSort(arr, i, partitionIndex - 1);
        }
    }

}