public class BinarySearch {

    public static void main(String[] args) {
        int[] arrays = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
        int target = 23;

        int index = binarySearch(arrays, target);
        System.out.println(index);
    }

    public static int binarySearch(int[] arrays, int target) {
        int low = 0;
        int high = arrays.length - 1;

        while(low <= high) {
            int mid = low + (high - low) / 2;
            if (arrays[mid] == target)
                return mid;

            if (arrays[mid] > target)
                high = mid - 1;

            else
                low = mid + 1;
        }

        return -1;
    }
}