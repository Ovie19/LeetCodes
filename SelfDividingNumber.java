import java.util.List;
import java.util.ArrayList;

class SelfDividingNumber {
    public static void main(String[] args) {
        List<Integer> result = selfDividingNumbers(1, 25);
        System.out.println(result);
    }

    public static List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> result = new ArrayList<Integer>();

        for(int index = left; index <= right; index++) {
            if (index < 10 || index % 11 == 0) {
                result.add(index);
                continue;
            }

            if (index % 10 == 0)
                continue;

            String numberString = index + "";
            for(int i = numberString.length() - 1; i >= 0; i--) {
                int number = Integer.parseInt(numberString.charAt(i) + "");
                if (index % number != 0)
                    break;
            }
            result.add(index);
        }
        return result;
    }
}