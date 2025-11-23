package LeetCode;

public class find1stMissingNumber {
    public static void main(String[] args) {
        int[] arr = {3, 4, -1, 1};
        System.out.println(findMissing(arr));
    }

    /*  Native Approach to find the missing positive number
    public static int findMissing(int[] arr) {
        HashSet<Integer> map = new HashSet<>();
        for (int num : arr) {
            if (num > 0) {
                map.add(num);
            }
        }
        int i = 1;
        while (true) {
            if (!map.contains(i)) {
                return i;
            }
            i++;
        }
    }
     */

    // Optimise way to solve this problem
    // we can use the cyclic sort algorithm here -> Cyclic sort= It is a alogarithm sort the array based on index. for example
    // you have array[] = [1,0] this alogirthm help on arr[i-1]=0 and arr[i] = 1, so interchange the value each other

    public static int findMissing(int[] arr) {
        int n = arr.length;
        int i = 0;
        while (i <n) {
            if (arr[i]>=0 && arr[i] <n && arr[i] != arr[arr[i]-1] ) {
                int temp = arr[arr[i]-1];
                arr[arr[i]-1] = arr[i];
                arr[i] = temp;
            } else {
                i++;
            }
        }
        for (i = 0; i < n; i++) {
            if (arr[i] != i+1) {
                return i+1;
            }

        }
        return n+1;
    }
}
