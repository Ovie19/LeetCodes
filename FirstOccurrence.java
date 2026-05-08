class FirstOccurrence {
    public static void main(String... args){
       int word = strStr("sadbutsad", "sad");
       System.out.println(word);

       word = strStr("hello", "lo");
       System.out.println(word);
    }

    public static int strStr(String haystack, String needle) {
        for(int i = 0; i <= haystack.length() - needle.length(); i++) {
            String substring = haystack.substring(i, needle.length() + i);
            System.out.println(substring);
            if(needle.equals(substring))
                return i;
        }

        return -1;
    }
}