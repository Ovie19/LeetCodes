class SquareRoot {
    public static void main(String[] args) {
        System.out.println(mySqrt(2147395600));
    }

    public static int mySqrt(int x) {
        long result = 0;

        for(long index = 1; index * index <= x; index++)
            result = index;

        return (int) result;
    }
}