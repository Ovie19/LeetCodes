class PalindromeNumber {
    public boolean isPalindrome(int x) {
        if (x < 0) return false;

        int number = 0;
        int oldNumber = x;

        while(oldNumber > 0) {
            number = number * 10 + oldNumber % 10;
            oldNumber /= 10;
        }

        if (number == x) return true;

        return false;
    }
}