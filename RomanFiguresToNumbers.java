class RomanFiguresToNumbers {
    public static void main(String[] args) {
        int number = romanToInt("MCMXCIV");
        System.out.println(number);
    }

    public static int romanToInt(String s) {
        int count = 0;

        for(int index = 0; index < s.length(); index++) {
            if (index  < s.length() - 1) {
                int currentNumeral = getCorrespondingNumberForRomanCharacter(s.charAt(index));
                int nextNumeral = getCorrespondingNumberForRomanCharacter(s.charAt(index + 1));

                if (currentNumeral < nextNumeral)
                    count -= currentNumeral;
                else
                    count += currentNumeral;
            }
            else
                count += getCorrespondingNumberForRomanCharacter(s.charAt(index));
        }

        return count;
    }

    public static int getCorrespondingNumberForRomanCharacter(char romanCharacter) {
        switch(romanCharacter) {
            case 'I':
                return 1;
            case 'V':
                return 5;
            case 'X':
                return 10;
            case 'L':
                return 50;
            case 'C':
                return 100;
            case 'D':
                return 500;
            case 'M':
                return 1000;
            default:
                return 0;
        }
    }
}