public class insertionSort {

    public static int sort(int[] arr) {
        int count = 0;
        for (int j = 1; j < arr.length; j++) {
            int key = arr[j];
            int i = j - 1;
            while(i >= 0 && arr[i] > key) {
                arr[i+1] = arr[i];
                count ++;
                i--;
            }
            arr[i+1] = key;
        }
        return count;
    }

    public static int[] generateArray(int n) {
        int[] result = new int[n];
        for (int i = 0; i < n/2; i++) {
            result[i] = (n/2) + i + 1;
            result[(n/2)+i] = i+1;
        }
        return result;
    }

    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    public static int[][] arrayTestSuite(int n) {
        int[][] arr = new int[n][];
        for (int i = 2; i <= n*2; i = i + 2) {
            arr[(i/2)-1] = generateArray(i);
        }
        return arr;
    }

    public static void main(String[] args) {
        int[][] tests = arrayTestSuite(20);
        for (int i = 0; i < tests.length; i++) {
            int s = sort(tests[i]);
            //printArray(tests[i]);
            int l = tests[i].length;
            //int a = l/2;
            //int b = (l*l)/8;
            int c = (l*l)/4;
            //int d = (l*(l-1))/2;
            System.out.println("Length = " + tests[i].length + ", swaps = " + s
                    // ", a = " + a
                    //+ ", b = " + b
                    + ", c = " + c);
                    //+ ", d = " + d);
            c = 0;
        }
    }
}
